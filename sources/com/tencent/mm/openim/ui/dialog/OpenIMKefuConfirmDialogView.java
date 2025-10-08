package com.tencent.mm.openim.ui.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import ht4.o0;
import ht4.u0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mx0.b0;
import mx0.i0;
import mx0.u;
import nx0.g0;
import ox0.i2;
import xx0.r;
import yx0.k;
import yx0.l;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\b\u0016\u0010\u0017B#\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0016\u0010\u0019J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/mm/openim/ui/dialog/OpenIMKefuConfirmDialogView;", "Lcom/tencent/mm/openim/ui/view/BaseDialogView;", "Lht4/o0;", "", "getCloseLayoutHeight", "", "getAnimationTime", "getContentViewLayoutId", "Lmx0/u;", "contact", "Loh5/f0;", "setContactInfo", "Lmx0/i0;", "confirmData", "setConfirmData", "Lxx0/r;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnConfirmDialogOpListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OpenIMKefuConfirmDialogView extends BaseDialogView implements o0 {

    /* renamed from: p1 */
    public TextView f68114p1;

    /* renamed from: q1 */
    public TextView f68115q1;

    /* renamed from: r1 */
    public ImageView f68116r1;

    /* renamed from: s1 */
    public TextView f68117s1;

    /* renamed from: t1 */
    public TextView f68118t1;

    /* renamed from: u1 */
    public TextView f68119u1;

    /* renamed from: v1 */
    public u f68120v1;

    /* renamed from: w1 */
    public r f68121w1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenIMKefuConfirmDialogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public View c(View root) {
        o.g(root, "root");
        View viewFindViewById = root.findViewById(R.id.c_b);
        o.f(viewFindViewById, "findViewById(...)");
        return (WeImageView) viewFindViewById;
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public void f(View view) {
        o.g(view, "view");
        View viewFindViewById = view.findViewById(R.id.c_n);
        o.f(viewFindViewById, "findViewById(...)");
        this.f68114p1 = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.c_h);
        o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(R.id.c_c);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f68115q1 = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.c_b);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = view.findViewById(R.id.hr4);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f68116r1 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.hr6);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f68117s1 = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.hr5);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f68118t1 = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.hr3);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f68119u1 = (TextView) viewFindViewById8;
        TextView textView = this.f68114p1;
        if (textView == null) {
            o.o("dialogTitle");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        TextView textView2 = this.f68115q1;
        if (textView2 == null) {
            o.o("confirmButton");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        TextView textView3 = this.f68115q1;
        if (textView3 == null) {
            o.o("confirmButton");
            throw null;
        }
        textView3.setOnClickListener(new k(this));
        setOnCloseClickListener(new l(this));
        setCanceledOnTouchOutside(true);
        setEnableDialogScroll(false);
        setEnableScrollRightClose(true);
        setIsFixDialogHeight(true);
        ((lx0.l) n0.c(lx0.l.class)).ya().add(this);
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public long getAnimationTime() {
        return 200L;
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public int getCloseLayoutHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.d7);
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public int getContentViewLayoutId() {
        return R.layout.boi;
    }

    public final void i(u uVar) {
        if (uVar == null) {
            return;
        }
        g0 g0Var = (g0) uVar;
        j(g0Var.field_openImAppId, ((i2) ((b0) n0.c(b0.class))).Na(g0Var.field_openImAppId, g0Var.field_openImDescWordingId));
    }

    public final void j(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            TextView textView = this.f68118t1;
            if (textView == null) {
                o.o("openImDescWording");
                throw null;
            }
            textView.setText("");
            TextView textView2 = this.f68118t1;
            if (textView2 != null) {
                textView2.setVisibility(4);
                return;
            } else {
                o.o("openImDescWording");
                throw null;
            }
        }
        if (o.b("3552365301", str)) {
            str2 = "@" + str2;
        }
        TextView textView3 = this.f68118t1;
        if (textView3 == null) {
            o.o("openImDescWording");
            throw null;
        }
        textView3.setText(str2);
        TextView textView4 = this.f68118t1;
        if (textView4 != null) {
            textView4.setVisibility(0);
        } else {
            o.o("openImDescWording");
            throw null;
        }
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, u0 u0Var) {
        if ((str == null || str.length() == 0) || u0Var == null) {
            return;
        }
        Object obj = u0Var.f264845d;
        if (obj instanceof wx0.k) {
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.openim.storage.OpenIMWordingInfo");
            wx0.k kVar = (wx0.k) obj;
            String str2 = kVar.field_appid;
            u uVar = this.f68120v1;
            if (o.b(str2, uVar != null ? ((g0) uVar).field_openImAppId : null)) {
                String str3 = kVar.field_wordingId;
                u uVar2 = this.f68120v1;
                if (o.b(str3, uVar2 != null ? ((g0) uVar2).field_openImDescWordingId : null)) {
                    m2.j("MicroMsg.OpenIMKefuConfirmDialogView", "onNotifyChange openImAppId: %s, wordingId: %s, wording: %s", kVar.field_appid, kVar.field_wordingId, kVar.field_wording);
                    j(kVar.field_appid, kVar.field_wording);
                }
            }
        }
    }

    public final void setConfirmData(i0 i0Var) {
        String str;
        u uVar = i0Var != null ? i0Var.f307452d : null;
        this.f68120v1 = uVar;
        TextView textView = this.f68117s1;
        if (textView == null) {
            o.o("nickNameTextView");
            throw null;
        }
        if (uVar == null || (str = ((g0) uVar).field_nickname) == null) {
            str = "";
        }
        textView.setText(str);
        i(uVar);
        if (i0Var != null) {
            String str2 = i0Var.f307454f;
            if (str2 == null || str2.length() == 0) {
                TextView textView2 = this.f68119u1;
                if (textView2 == null) {
                    o.o("antispamTips");
                    throw null;
                }
                textView2.setVisibility(8);
            } else {
                TextView textView3 = this.f68119u1;
                if (textView3 == null) {
                    o.o("antispamTips");
                    throw null;
                }
                textView3.setText(i0Var.f307454f);
                TextView textView4 = this.f68119u1;
                if (textView4 == null) {
                    o.o("antispamTips");
                    throw null;
                }
                textView4.setVisibility(0);
            }
        }
        ImageView imageView = this.f68116r1;
        if (imageView != null) {
            com.tencent.mm.pluginsdk.ui.u.a(imageView, uVar != null ? ((g0) uVar).field_username : null);
        } else {
            o.o("avatarImageView");
            throw null;
        }
    }

    public final void setContactInfo(u uVar) {
        String str;
        TextView textView = this.f68117s1;
        if (textView == null) {
            o.o("nickNameTextView");
            throw null;
        }
        if (uVar == null || (str = ((g0) uVar).field_nickname) == null) {
            str = "";
        }
        textView.setText(str);
        i(uVar);
        ImageView imageView = this.f68116r1;
        if (imageView != null) {
            com.tencent.mm.pluginsdk.ui.u.a(imageView, uVar != null ? ((g0) uVar).field_username : null);
        } else {
            o.o("avatarImageView");
            throw null;
        }
    }

    public final void setOnConfirmDialogOpListener(r rVar) {
        this.f68121w1 = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIMKefuConfirmDialogView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
