package c72;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import md2.k4;
import wq4.e16;
import wq4.h16;
import wq4.qe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class h0 {

    /* renamed from: a */
    public final x f20063a;

    /* renamed from: b */
    public final String f20064b;

    /* renamed from: c */
    public e80.a1 f20065c;

    /* renamed from: d */
    public View f20066d;

    public h0(x controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f20063a = controller;
        this.f20064b = controller.f20174m + "_Editor";
    }

    public final void a() {
        e80.a1 a1Var = this.f20065c;
        if (a1Var != null) {
            ((StickerEditorContainer) a1Var).d();
        }
        this.f20065c = null;
    }

    public final void b(int i16, int i17, String pictureFilePath) throws Resources.NotFoundException {
        LinkedList linkedList;
        ve0 ve0Var;
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(pictureFilePath, "pictureFilePath");
        x xVar = this.f20063a;
        xVar.c4("launchStickerEditorContainer_" + i16);
        if (i16 == 1) {
            qe0 qe0Var = ((h62.g) xVar.business(h62.g.class)).f259260g;
            String string = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? null : ve0Var.f412439n;
            if (!(!(string == null || string.length() == 0))) {
                string = null;
            }
            if (string == null) {
                string = xVar.B3().getResources().getString(R.string.ljw);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            xVar.O3("buildStickerEditorInitConfigData_" + i16, string);
        } else if (i16 == 2) {
            String source = "buildStickerEditorInitConfigData_" + i16;
            xVar.getClass();
            kotlin.jvm.internal.o.g(source, "source");
            if (xVar.f20178q == null) {
                xVar.i4(source.concat(" buildDefaultStickerPicItem"), new qe0());
            }
        }
        e16 e16VarP3 = xVar.P3(i16, i17, pictureFilePath);
        Bitmap bitmap = ((h62.g) xVar.business(h62.g.class)).f259261h;
        LinkedList textItemRestoreDataList = e16VarP3.f397844h.f408220d;
        kotlin.jvm.internal.o.f(textItemRestoreDataList, "textItemRestoreDataList");
        ve0 ve0Var2 = (ve0) ph5.n0.X(textItemRestoreDataList);
        String str = this.f20064b;
        if (ve0Var2 != null) {
            if (ve0Var2.f412442q == null) {
                ve0Var2.f412442q = new h16();
            }
            ve0Var2.f412442q.f400457d = bitmap != null;
            StringBuilder sb6 = new StringBuilder("launchStickerEditorContainer set genExtraConfig:");
            h16 genExtraConfig = ve0Var2.f412442q;
            kotlin.jvm.internal.o.f(genExtraConfig, "genExtraConfig");
            sb6.append(ah0.b0.g(genExtraConfig));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "launchStickerEditorContainer stickerType:" + i16 + ", containerMode:" + i17 + ",pictureFilePath:" + pictureFilePath + ", containerMode:" + i17 + ' ' + h62.g.f259258u.a(e16VarP3) + '!', null);
        e80.a1 a1VarAa = ((d80.h2) ((e80.b1) bv4.n0.c(e80.b1.class))).aa(xVar.B3(), e16VarP3, new e80.i1(new y(this), new z(this), new a0(this), new c0(this, i16)));
        if (a1VarAa != null) {
            this.f20065c = a1VarAa;
            StickerEditorContainer stickerEditorContainer = (StickerEditorContainer) a1VarAa;
            this.f20066d = stickerEditorContainer;
            ViewGroup viewGroup = xVar.f20184w;
            if (viewGroup != null && viewGroup.indexOfChild(stickerEditorContainer) == -1) {
                xVar.S3();
                View view = this.f20066d;
                if (view != null) {
                    k4.f304092a.Q2(view);
                }
                if (i16 == 1) {
                    View view2 = this.f20066d;
                    if (view2 != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(4);
                        Collections.reverse(arrayList);
                        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerEditorWidget", "launchStickerEditorContainer", "(IILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerEditorWidget", "launchStickerEditorContainer", "(IILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    ViewGroup viewGroup2 = xVar.f20184w;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(this.f20066d);
                    }
                } else {
                    ViewGroup viewGroup3 = xVar.f20184w;
                    if (viewGroup3 != null) {
                        viewGroup3.addView(this.f20066d, 0);
                    }
                }
                View view3 = this.f20066d;
                ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = xVar.f20182u.f20153a.y;
                }
            }
            if (bitmap != null) {
                c("launchStickerEditorContainer", bitmap);
            }
            xVar.R3(false);
            xVar.Q3(false);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "launchStickerEditorContainer fail,sticker editor container is null!", null);
            xVar.a4("launchLiveStickerEditorContainer fail");
        }
    }

    public final void c(String source, Bitmap bitmap) {
        e80.a1 a1Var;
        kotlin.jvm.internal.o.g(source, "source");
        String strConcat = source.concat("_replaceTextBitmap");
        x xVar = this.f20063a;
        qe0 qe0Var = xVar.f20178q;
        qe0 qe0VarH = null;
        if (qe0Var != null && (a1Var = this.f20065c) != null) {
            qe0VarH = ((StickerEditorContainer) a1Var).h(1, qe0Var, bitmap);
        }
        xVar.i4(strConcat, qe0VarH);
    }
}
