package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper;", "", "()V", "Companion", "UserInfoHelper", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FinderBottomCustomDialogHelper {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "FinderBottomCustomDialogHelper";

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b0\u00101J@\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000bJ*\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006JP\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00112\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\tJ2\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00102\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\tJ\"\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0010J(\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u007f\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010!\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b&\u0010'J\u0089\u0001\u0010)\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020(2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b)\u0010*J\u008b\u0001\u0010,\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010 \u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b.\u0010/\u00a8\u00062"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion;", "", "Landroid/content/Context;", "context", "", "finderUserName", "Landroid/content/DialogInterface$OnClickListener;", "lok", "lcancel", "Landroid/content/DialogInterface$OnDismissListener;", "dismiss", "", "alwaysDarkMode", "Loh5/f0;", "showUserInfoConfirmDialog", "showUserInfoConfirmDialogOnLiveRedPacket", "Landroid/app/Activity;", "", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "Landroid/content/Intent;", "intent", "requestCode", "ldismiss", "showCreateFinderUserDialogOnLiveWithCallback", "showRealNameCertificationDialogWithCallback", "showCreateFinderUserDialog", "showRealNameCertificationDialog", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "content", "showOverSeaAgreeConfirmDiaglog", "Landroid/graphics/drawable/Drawable;", "iconDrawable", "iconColor", "msg", "ok", "cancel", "btnStyle", "Lcom/tencent/mm/ui/widget/dialog/i1;", "showConfirmMsgDialog", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnDismissListener;)Lcom/tencent/mm/ui/widget/dialog/i1;", "Landroid/view/View;", "showConfirmDialog", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;ILjava/lang/String;Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnDismissListener;Z)Lcom/tencent/mm/ui/widget/dialog/i1;", "showFinderIcon", "showConfirmTextDialog", "(Landroid/content/Context;Landroid/graphics/drawable/Drawable;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/content/DialogInterface$OnClickListener;Ljava/lang/Boolean;Landroid/content/DialogInterface$OnClickListener;Landroid/content/DialogInterface$OnDismissListener;)Lcom/tencent/mm/ui/widget/dialog/i1;", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.i iVar) {
            this();
        }

        public static /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 showConfirmDialog$default(Companion companion, Context context, Drawable drawable, int i16, String str, View view, String str2, String str3, Integer num, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener, boolean z16, int i17, Object obj) {
            return companion.showConfirmDialog(context, (i17 & 2) != 0 ? null : drawable, (i17 & 4) != 0 ? -1 : i16, str, view, str2, str3, (i17 & 128) != 0 ? 0 : num, onClickListener, (i17 & 512) != 0 ? null : onClickListener2, (i17 & 1024) != 0 ? null : onDismissListener, (i17 & 2048) != 0 ? false : z16);
        }

        public static /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 showConfirmMsgDialog$default(Companion companion, Context context, Drawable drawable, int i16, String str, String str2, String str3, String str4, Integer num, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener, int i17, Object obj) {
            return companion.showConfirmMsgDialog(context, (i17 & 2) != 0 ? null : drawable, (i17 & 4) != 0 ? -1 : i16, str, str2, str3, str4, (i17 & 128) != 0 ? 0 : num, onClickListener, (i17 & 512) != 0 ? null : onClickListener2, (i17 & 1024) != 0 ? null : onDismissListener);
        }

        public static /* synthetic */ void showCreateFinderUserDialog$default(Companion companion, Context context, int i16, Intent intent, int i17, Object obj) {
            if ((i17 & 4) != 0) {
                intent = null;
            }
            companion.showCreateFinderUserDialog(context, i16, intent);
        }

        public static /* synthetic */ void showRealNameCertificationDialogWithCallback$default(Companion companion, Activity activity, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener, int i16, Object obj) {
            if ((i16 & 2) != 0) {
                onClickListener = null;
            }
            if ((i16 & 4) != 0) {
                onClickListener2 = null;
            }
            if ((i16 & 8) != 0) {
                onDismissListener = null;
            }
            companion.showRealNameCertificationDialogWithCallback(activity, onClickListener, onClickListener2, onDismissListener);
        }

        public static /* synthetic */ void showUserInfoConfirmDialog$default(Companion companion, Context context, String str, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener, boolean z16, int i16, Object obj) {
            if ((i16 & 16) != 0) {
                onDismissListener = null;
            }
            DialogInterface.OnDismissListener onDismissListener2 = onDismissListener;
            if ((i16 & 32) != 0) {
                z16 = false;
            }
            companion.showUserInfoConfirmDialog(context, str, onClickListener, onClickListener2, onDismissListener2, z16);
        }

        public final com.tencent.mm.ui.widget.dialog.i1 showConfirmDialog(Context context, Drawable iconDrawable, int iconColor, String title, View content, String ok6, String cancel, Integer btnStyle, final DialogInterface.OnClickListener lok, final DialogInterface.OnClickListener lcancel, final DialogInterface.OnDismissListener ldismiss, boolean alwaysDarkMode) {
            final RoundedCornerFrameLayout roundedCornerFrameLayout;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(content, "content");
            final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            i1Var.s(alwaysDarkMode);
            if (alwaysDarkMode) {
                View viewInflate = View.inflate(context, R.layout.aem, null);
                kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
                roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            } else {
                View viewInflate2 = View.inflate(context, R.layout.ael, null);
                kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
                roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate2;
            }
            ((FrameLayout) roundedCornerFrameLayout.findViewById(R.id.f41018eb4)).addView(content);
            WeImageView weImageView = (WeImageView) roundedCornerFrameLayout.findViewById(R.id.ehp);
            if (iconDrawable != null) {
                weImageView.setImageDrawable(iconDrawable);
            } else {
                weImageView.setImageDrawable(is4.a.i(context, R.raw.icons_outlined_finder_icon));
            }
            if (iconColor != -1) {
                weImageView.setIconColor(iconColor);
            } else {
                weImageView.setIconColor(is4.a.d(context, R.color.f35367a7));
            }
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(title)) {
                textView.setText(title);
            }
            Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(ok6)) {
                button.setText(ok6);
            }
            Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(cancel)) {
                button2.setText(cancel);
            }
            kotlin.jvm.internal.o.d(button);
            com.tencent.mm.ui.sj.a(button);
            kotlin.jvm.internal.o.d(button2);
            com.tencent.mm.ui.sj.a(button2);
            roundedCornerFrameLayout.b(com.tencent.mm.ui.lk.a(context, 12), com.tencent.mm.ui.lk.a(context, 12), 0.0f, 0.0f);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmDialog$1
                private byte _hellAccFlag_;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    i1Var.t();
                    DialogInterface.OnClickListener onClickListener = lok;
                    if (onClickListener != null) {
                        onClickListener.onClick(null, -1);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmDialog$2
                private byte _hellAccFlag_;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    i1Var.t();
                    DialogInterface.OnClickListener onClickListener = lcancel;
                    if (onClickListener != null) {
                        onClickListener.onClick(null, -2);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            i1Var.f198453d = new com.tencent.mm.ui.widget.dialog.y0() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmDialog$3
                @Override // com.tencent.mm.ui.widget.dialog.y0
                public final void onDismiss() {
                    DialogInterface.OnDismissListener onDismissListener = ldismiss;
                    if (onDismissListener != null) {
                        onDismissListener.onDismiss(null);
                    }
                }
            };
            i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmDialog$4
                @Override // tw4.o4
                public final void onCreateMMMenu(tw4.g4 g4Var) {
                    g4Var.clear();
                    i1Var.o(null);
                    i1Var.o(roundedCornerFrameLayout);
                }
            };
            if (btnStyle != null && btnStyle.intValue() == 1) {
                button.setTextColor(context.getResources().getColor(R.color.f36369ab3));
                button.setBackground(context.getResources().getDrawable(R.drawable.a7_));
            }
            i1Var.e(true);
            i1Var.u();
            return i1Var;
        }

        public final com.tencent.mm.ui.widget.dialog.i1 showConfirmMsgDialog(Context context, Drawable iconDrawable, int iconColor, String title, String msg, String ok6, String cancel, Integer btnStyle, DialogInterface.OnClickListener lok, DialogInterface.OnClickListener lcancel, DialogInterface.OnDismissListener ldismiss) {
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(msg, "msg");
            View viewInflate = View.inflate(context, R.layout.aei, null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.f41398ft3);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            textView.setText(msg);
            return showConfirmDialog$default(this, context, iconDrawable, iconColor, title, viewInflate, ok6, cancel, btnStyle, lok, lcancel, ldismiss, false, 2048, null);
        }

        public final com.tencent.mm.ui.widget.dialog.i1 showConfirmTextDialog(Context context, Drawable iconDrawable, int iconColor, String title, String content, String ok6, String cancel, Integer btnStyle, final DialogInterface.OnClickListener lok, Boolean showFinderIcon, final DialogInterface.OnClickListener lcancel, final DialogInterface.OnDismissListener ldismiss) {
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(content, "content");
            final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            View viewInflate = View.inflate(context, R.layout.aen, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            final RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            ((TextView) roundedCornerFrameLayout.findViewById(R.id.f41018eb4)).setText(content);
            WeImageView weImageView = (WeImageView) roundedCornerFrameLayout.findViewById(R.id.ehp);
            if (iconDrawable != null) {
                weImageView.setImageDrawable(iconDrawable);
            } else {
                weImageView.setImageDrawable(is4.a.i(context, R.raw.icons_outlined_finder_icon));
            }
            if (iconColor != -1) {
                weImageView.setIconColor(iconColor);
            } else {
                weImageView.setIconColor(is4.a.d(context, R.color.f35367a7));
            }
            if (kotlin.jvm.internal.o.b(showFinderIcon, Boolean.TRUE)) {
                weImageView.setVisibility(0);
            } else {
                weImageView.setVisibility(8);
            }
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.g4e);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(title)) {
                textView.setText(title);
            }
            Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(ok6)) {
                button.setText(ok6);
            }
            Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(cancel)) {
                button2.setText(cancel);
            }
            roundedCornerFrameLayout.b(com.tencent.mm.ui.lk.a(context, 12), com.tencent.mm.ui.lk.a(context, 12), 0.0f, 0.0f);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$1
                private byte _hellAccFlag_;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    i1Var.t();
                    DialogInterface.OnClickListener onClickListener = lok;
                    if (onClickListener != null) {
                        onClickListener.onClick(null, -1);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$2
                private byte _hellAccFlag_;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    i1Var.t();
                    DialogInterface.OnClickListener onClickListener = lcancel;
                    if (onClickListener != null) {
                        onClickListener.onClick(null, -2);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            i1Var.f198453d = new com.tencent.mm.ui.widget.dialog.y0() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$3
                @Override // com.tencent.mm.ui.widget.dialog.y0
                public final void onDismiss() {
                    DialogInterface.OnDismissListener onDismissListener = ldismiss;
                    if (onDismissListener != null) {
                        onDismissListener.onDismiss(null);
                    }
                }
            };
            i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showConfirmTextDialog$4
                @Override // tw4.o4
                public final void onCreateMMMenu(tw4.g4 g4Var) {
                    g4Var.clear();
                    i1Var.o(null);
                    i1Var.o(roundedCornerFrameLayout);
                }
            };
            if (btnStyle != null && btnStyle.intValue() == 1) {
                button.setTextColor(context.getResources().getColor(R.color.f36369ab3));
                button.setBackground(context.getResources().getDrawable(R.drawable.a7_));
                button2.setTextColor(context.getResources().getColor(R.color.a3c));
            }
            i1Var.e(true);
            i1Var.u();
            return i1Var;
        }

        public final void showCreateFinderUserDialog(final Context context, final int i16, final Intent intent) {
            kotlin.jvm.internal.o.g(context, "context");
            String string = context.getString(R.string.f47250cs1);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.cry);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getString(R.string.f47249cs0);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = context.getString(R.string.crx);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            showConfirmMsgDialog$default(this, context, null, 0, string, string2, string3, string4, null, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showCreateFinderUserDialog$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i17) {
                    Intent intent2 = intent;
                    if (intent2 == null) {
                        intent2 = new Intent();
                    }
                    intent2.putExtra("key_create_scene", i16);
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ob(context, intent2);
                    ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).yc(yc2.c3.f433777g);
                }
            }, null, new DialogInterface.OnDismissListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showCreateFinderUserDialog$2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).yc(yc2.c3.f433776f);
                }
            }, t51.l.CTRL_INDEX, null);
        }

        public final void showCreateFinderUserDialogOnLiveWithCallback(final Activity context, final int i16, final Intent intent, final int i17, final DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
            kotlin.jvm.internal.o.g(context, "context");
            String string = context.getString(R.string.csj);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.cru);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getString(R.string.d0h);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = context.getString(R.string.crx);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            showConfirmMsgDialog$default(this, context, null, 0, string, string2, string3, string4, 1, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showCreateFinderUserDialogOnLiveWithCallback$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i18) {
                    Intent intent2 = intent;
                    if (intent2 == null) {
                        intent2 = new Intent();
                    }
                    intent2.putExtra("key_create_scene", i16);
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sb(context, intent2, i17);
                    DialogInterface.OnClickListener onClickListener3 = onClickListener;
                    if (onClickListener3 != null) {
                        onClickListener3.onClick(dialogInterface, i18);
                    }
                }
            }, onClickListener2, onDismissListener, 6, null);
        }

        public final void showOverSeaAgreeConfirmDiaglog(Context context, String title, String content, final DialogInterface.OnClickListener onClickListener) {
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(title, "title");
            kotlin.jvm.internal.o.g(content, "content");
            final com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
            View viewInflate = View.inflate(context, R.layout.aeo, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
            final RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
            roundedCornerFrameLayout.b(com.tencent.mm.ui.lk.a(context, 12), com.tencent.mm.ui.lk.a(context, 12), 0.0f, 0.0f);
            ((TextView) roundedCornerFrameLayout.findViewById(R.id.g4e)).setText(title);
            ((TextView) roundedCornerFrameLayout.findViewById(R.id.f41018eb4)).setText(content);
            TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.prm);
            TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.pri);
            String string = rg0.j1.u().d().l(274436, "").toString();
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                string = com.tencent.mm.sdk.platformtools.k2.e();
            }
            String str = (com.tencent.mm.sdk.platformtools.x8.K0(string) || com.tencent.mm.sdk.platformtools.x8.w0(string)) ? string : "";
            String string2 = context.getResources().getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), str, "setting", 0, 0);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getResources().getString(R.string.k4f, com.tencent.mm.sdk.platformtools.k2.d(), str);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String str2 = String.format("<a href='%s'>%s</a>", Arrays.copyOf(new Object[]{string3, context.getResources().getString(R.string.gb8)}, 2));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            textView.setText(str2);
            String str3 = String.format("<a href='%s'>%s</a>", Arrays.copyOf(new Object[]{string2, context.getResources().getString(R.string.hln)}, 2));
            kotlin.jvm.internal.o.f(str3, "format(...)");
            textView2.setText(str3);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(textView, 1);
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(textView2, 1);
            Button button = (Button) roundedCornerFrameLayout.findViewById(R.id.khs);
            Button button2 = (Button) roundedCornerFrameLayout.findViewById(R.id.b5i);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$1
                private byte _hellAccFlag_;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    i1Var.t();
                    DialogInterface.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null, -1);
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$2
                private byte _hellAccFlag_;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    i1Var.t();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            i1Var.f198461i = new tw4.o4() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showOverSeaAgreeConfirmDiaglog$3
                @Override // tw4.o4
                public final void onCreateMMMenu(tw4.g4 g4Var) {
                    g4Var.clear();
                    i1Var.o(null);
                    i1Var.o(roundedCornerFrameLayout);
                }
            };
            i1Var.e(true);
            i1Var.u();
        }

        public final void showRealNameCertificationDialog(final Activity context) {
            kotlin.jvm.internal.o.g(context, "context");
            Drawable drawableI = is4.a.i(context, R.raw.icons_outlined_wechat);
            int iD = is4.a.d(context, R.color.a9e);
            String string = context.getString(R.string.f47905f15);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.f0x);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getString(R.string.f0y);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = context.getString(R.string.f0w);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            showConfirmMsgDialog$default(this, context, drawableI, iD, string, string2, string3, string4, null, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showRealNameCertificationDialog$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i16) {
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Jg(context, null);
                    ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).yc(yc2.c3.f433777g);
                }
            }, null, new DialogInterface.OnDismissListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showRealNameCertificationDialog$2
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).yc(yc2.c3.f433776f);
                }
            }, 640, null);
        }

        public final void showRealNameCertificationDialogWithCallback(final Activity context, final DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener) {
            kotlin.jvm.internal.o.g(context, "context");
            Drawable drawableI = is4.a.i(context, R.raw.icons_outlined_finder_icon);
            int iD = is4.a.d(context, R.color.f35367a7);
            String string = context.getString(R.string.csj);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.cre);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getString(R.string.f0y);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String string4 = context.getString(R.string.f0w);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            showConfirmMsgDialog(context, drawableI, iD, string, string2, string3, string4, 1, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$Companion$showRealNameCertificationDialogWithCallback$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i16) {
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    ((com.tencent.mm.plugin.finder.assist.j0) mVarC).Jg(context, null);
                    DialogInterface.OnClickListener onClickListener3 = onClickListener;
                    if (onClickListener3 != null) {
                        onClickListener3.onClick(dialogInterface, i16);
                    }
                }
            }, onClickListener2, onDismissListener);
        }

        public final void showUserInfoConfirmDialog(Context context, String finderUserName, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnDismissListener onDismissListener, boolean z16) {
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
            String string = context.getString(R.string.f9m);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.f9o);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getString(R.string.f9l);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            View viewInflate = z16 ? View.inflate(context, R.layout.aek, null) : View.inflate(context, R.layout.aej, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            new UserInfoHelper(context, finderUserName, (ViewGroup) viewInflate).load(new FinderBottomCustomDialogHelper$Companion$showUserInfoConfirmDialog$1$1(context, string, viewInflate, string2, string3, onClickListener, onClickListener2, z16, onDismissListener));
        }

        public final void showUserInfoConfirmDialogOnLiveRedPacket(Context context, String finderUserName, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
            String string = context.getString(R.string.f9m);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.f9o);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getString(R.string.f9l);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            View viewInflate = View.inflate(context, R.layout.aej, null);
            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            new UserInfoHelper(context, finderUserName, (ViewGroup) viewInflate).load(new FinderBottomCustomDialogHelper$Companion$showUserInfoConfirmDialogOnLiveRedPacket$1$1(context, string, viewInflate, string2, string3, onClickListener, onClickListener2));
        }
    }

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u001f\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\b4\u00105J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0002J(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J,\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010#\u001a\u00020\u00042\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00040 R\u0017\u0010%\u001a\u00020$8\u0006\u00a2\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\n\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\b\u0012\u0002\b\u0003\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b1\u00102R\"\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00040 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\"\u00103\u00a8\u00067"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$UserInfoHelper;", "Lcom/tencent/mm/modelbase/u0;", "", gl.d4.COL_USERNAME, "Loh5/f0;", "doSceneForUserInfo", "loadInternal", "Lb32/s1;", "finderContact", "Landroid/view/ViewGroup;", "userInfoContainer", "handleNickname", "handleAuth", "locationText", "", "getLocationTextWidth", MimeTypes.BASE_TYPE_TEXT, "", "availableWidth", "nameExtWidth", "setProfileTextWidth", "getChangeLeftRegionWidth", "getTotalAvailableWidth", "Lcom/tencent/mm/plugin/finder/profile/uic/j2;", "userExtInfo", "getUserTagText", "errType", "errCode", "errMsg", "Lcom/tencent/mm/modelbase/n1;", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "onSceneEnd", "Lkotlin/Function1;", "", "callback", "load", "Landroid/content/Context;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getUsername", "()Ljava/lang/String;", "Landroid/view/ViewGroup;", "Lcom/tencent/mm/ui/widget/dialog/r3;", "loadingDialog", "Lcom/tencent/mm/ui/widget/dialog/r3;", "Lde5/c;", "dialogRunnable", "Lde5/c;", "Ldi5/l;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/view/ViewGroup;)V", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes2.dex */
    public static final class UserInfoHelper implements com.tencent.mm.modelbase.u0 {
        public static final String TAG = "ProfileHeaderHelper";
        private di5.l callback;
        private final Context context;
        private de5.c dialogRunnable;
        private com.tencent.mm.ui.widget.dialog.r3 loadingDialog;
        private final ViewGroup userInfoContainer;
        private final String username;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final rj.l userExtInfoCache = new rj.l(100);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00038\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\b\t\u0010\n\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderBottomCustomDialogHelper$UserInfoHelper$Companion;", "", "Lrj/l;", "", "Lcom/tencent/mm/plugin/finder/profile/uic/j2;", "userExtInfoCache", "Lrj/l;", "getUserExtInfoCache", "()Lrj/l;", "TAG", "Ljava/lang/String;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.i iVar) {
                this();
            }

            public final rj.l getUserExtInfoCache() {
                return UserInfoHelper.userExtInfoCache;
            }
        }

        public UserInfoHelper(Context context, String username, ViewGroup userInfoContainer) {
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(username, "username");
            kotlin.jvm.internal.o.g(userInfoContainer, "userInfoContainer");
            this.context = context;
            this.username = username;
            this.userInfoContainer = userInfoContainer;
            this.callback = FinderBottomCustomDialogHelper$UserInfoHelper$callback$1.INSTANCE;
        }

        private final void doSceneForUserInfo(String str) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "doSceneForUserInfo, username:" + str, null);
            de5.c cVar = this.dialogRunnable;
            if (cVar != null) {
                cVar.cancel(false);
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$UserInfoHelper$doSceneForUserInfo$1
                @Override // java.lang.Runnable
                public final void run() {
                    FinderBottomCustomDialogHelper.UserInfoHelper userInfoHelper = this.this$0;
                    userInfoHelper.loadingDialog = com.tencent.mm.ui.widget.dialog.r3.g(userInfoHelper.getContext(), this.this$0.getContext().getString(R.string.ggd), true, 3, null);
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            this.dialogRunnable = t0Var.z(runnable, 1500L, false);
            rg0.j1.d().a(3736, this);
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            g32.r6 r6Var = new g32.r6(str, 0L, null, 0, null, 0, 0L, false, null, 0L, null, null, null, false, false, null, false, null, 262126, null);
            r6Var.f235681i = true;
            s1VarD.g(r6Var);
        }

        private final float getChangeLeftRegionWidth(String text) {
            if (this.userInfoContainer.findViewById(R.id.fxd).getVisibility() == 0) {
                return 0.0f + is4.a.f(this.userInfoContainer.getContext(), R.dimen.f36511cs);
            }
            return 0.0f;
        }

        private final float getLocationTextWidth(String locationText) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(locationText)) {
                return 0.0f;
            }
            return ((TextView) this.userInfoContainer.findViewById(R.id.ov9)).getPaint().measureText(locationText);
        }

        private final int getTotalAvailableWidth() {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Context context = this.userInfoContainer.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "screen width :" + displayMetrics.widthPixels, null);
            return displayMetrics.widthPixels - is4.a.f(this.userInfoContainer.getContext(), R.dimen.f37243xl);
        }

        private final String getUserTagText(com.tencent.mm.plugin.finder.profile.uic.j2 userExtInfo) {
            LinkedList linkedList = userExtInfo.f116961d;
            if (linkedList.isEmpty()) {
                return "";
            }
            StringBuilder sb6 = new StringBuilder();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(" ");
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = this.context;
            String string = sb6.toString();
            ((w90.e) xVar).getClass();
            String string2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, string).toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        }

        private final void handleAuth(b32.s1 s1Var) {
            FinderAuthInfo finderAuthInfo;
            wq4.mj mjVarA;
            if (s1Var != null && (mjVarA = b32.d.a(s1Var, false)) != null && (finderAuthInfoE = b32.d.e(mjVarA)) != null) {
                finderAuthInfo = finderAuthInfoE;
            } else if (s1Var != null) {
                FinderAuthInfo finderAuthInfoE = s1Var.field_authInfo;
                finderAuthInfo = finderAuthInfoE;
            } else {
                finderAuthInfo = null;
            }
            if (finderAuthInfo == null) {
                StringBuilder sb6 = new StringBuilder("[handleAuthGenerator] profileContact=");
                sb6.append(s1Var != null);
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileHeaderUIC", sb6.toString(), null);
            } else {
                if (finderAuthInfo.getAuthIconType() <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderProfileHeaderUIC", "[handleAuthGenerator] authIconType<=0", null);
                    return;
                }
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.g1 g1Var = b32.g1.f11555a;
                View viewFindViewById = this.userInfoContainer.findViewById(R.id.fxd);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                pp2.la.a(g1Var, (ImageView) viewFindViewById, finderAuthInfo, 0, 4, null);
            }
        }

        private final void handleNickname(b32.s1 s1Var, ViewGroup viewGroup) {
            if (s1Var == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = viewGroup.findViewById(R.id.fzm).getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            TextView textView = (TextView) viewGroup.findViewById(R.id.ov9);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.fzn);
            ImageView imageView = (ImageView) viewGroup.findViewById(R.id.fxe);
            if (textView.getVisibility() == 4) {
                layoutParams2.f6572j = -1;
                layoutParams2.f6568h = R.id.fxf;
                layoutParams2.f6574k = R.id.fxf;
            } else {
                layoutParams2.f6572j = R.id.fxg;
                layoutParams2.f6568h = -1;
                layoutParams2.f6574k = -1;
            }
            viewGroup.findViewById(R.id.fzm).setLayoutParams(layoutParams2);
            com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(s1Var.field_avatarUrl, null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void loadInternal() {
            Object obj = userExtInfoCache.get(this.username);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            String userTagText = getUserTagText((com.tencent.mm.plugin.finder.profile.uic.j2) obj);
            b32.s1 s1VarB = b32.h.f11556a.b(this.username);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = this.context;
            String strG0 = s1VarB != null ? s1VarB.G0() : null;
            ((w90.e) xVar).getClass();
            String string = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            int totalAvailableWidth = getTotalAvailableWidth();
            float changeLeftRegionWidth = getChangeLeftRegionWidth(string);
            float fMeasureText = ((TextView) this.userInfoContainer.findViewById(R.id.fzn)).getPaint().measureText(string);
            float locationTextWidth = getLocationTextWidth(userTagText);
            float f16 = totalAvailableWidth;
            if (fMeasureText + changeLeftRegionWidth > f16 || locationTextWidth > f16) {
                setProfileTextWidth(string, userTagText, totalAvailableWidth - is4.a.f(this.userInfoContainer.getContext(), R.dimen.f36506cn), (int) changeLeftRegionWidth);
            } else {
                setProfileTextWidth(string, userTagText, totalAvailableWidth, (int) changeLeftRegionWidth);
            }
            handleNickname(s1VarB, this.userInfoContainer);
            handleAuth(s1VarB);
            this.callback.invoke(Boolean.TRUE);
        }

        private final void setProfileTextWidth(String str, String str2, int i16, int i17) {
            ((TextView) this.userInfoContainer.findViewById(R.id.fzn)).setMaxWidth(i16 - i17);
            ((TextView) this.userInfoContainer.findViewById(R.id.fzn)).setText(str);
            ((TextView) this.userInfoContainer.findViewById(R.id.ov9)).setMaxWidth(i16);
            ((TextView) this.userInfoContainer.findViewById(R.id.ov9)).setText(str2);
        }

        public final Context getContext() {
            return this.context;
        }

        public final String getUsername() {
            return this.username;
        }

        public final void load(di5.l callback) {
            kotlin.jvm.internal.o.g(callback, "callback");
            this.callback = callback;
            if (userExtInfoCache.k(this.username)) {
                loadInternal();
            } else {
                doSceneForUserInfo(this.username);
            }
        }

        @Override // com.tencent.mm.modelbase.u0
        public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.loadingDialog;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            de5.c cVar = this.dialogRunnable;
            if (cVar != null) {
                cVar.cancel(false);
            }
            if (i16 != 0 || i17 != 0) {
                this.callback.invoke(Boolean.FALSE);
            } else if (n1Var instanceof g32.r6) {
                StringBuilder sb6 = new StringBuilder("username=");
                sb6.append(this.username);
                sb6.append(", scene username=");
                g32.r6 r6Var = (g32.r6) n1Var;
                FinderContact finderContactV = r6Var.V();
                sb6.append(finderContactV != null ? finderContactV.getUsername() : null);
                com.tencent.mm.sdk.platformtools.m2.j(TAG, sb6.toString(), null);
                rj.l lVar = userExtInfoCache;
                com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) lVar.get(this.username);
                if (j2Var == null) {
                    j2Var = new com.tencent.mm.plugin.finder.profile.uic.j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
                }
                j2Var.f116959b = r6Var.f235692w;
                j2Var.f116960c = r6Var.f235693x;
                j2Var.f116958a = r6Var.f235691v;
                j2Var.f116961d = new LinkedList(r6Var.f235690u);
                com.tencent.mm.protobuf.f fVar = r6Var.f235684o.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
                j2Var.f116963f = ((FinderUserPageResponse) fVar).getWxaShopInfo();
                com.tencent.mm.protobuf.f fVar2 = r6Var.f235684o.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderUserPageResponse");
                LinkedList<FinderJumpInfo> jump_info = ((FinderUserPageResponse) fVar2).getJump_info();
                kotlin.jvm.internal.o.f(jump_info, "getJump_info(...)");
                j2Var.f116970m = jump_info;
                lVar.put(this.username, j2Var);
                new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postUI(new Runnable() { // from class: com.tencent.mm.plugin.finder.view.FinderBottomCustomDialogHelper$UserInfoHelper$onSceneEnd$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.this$0.loadInternal();
                    }
                });
            }
            rg0.j1.d().s(3736, this);
        }
    }
}
