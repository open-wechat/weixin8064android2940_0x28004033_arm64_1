package com.tencent.mm.openim.ui.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.openim.ui.view.BaseDialogView;
import com.tencent.mm.pluginsdk.ui.u;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o60.r;
import yx0.a;
import yx0.d;
import yx0.e;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0010\u0010\u0011B#\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0010\u0010\u0013J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a8\u0006\u0014"}, d2 = {"Lcom/tencent/mm/openim/ui/dialog/OpenIMConfirmDialogView;", "Lcom/tencent/mm/openim/ui/view/BaseDialogView;", "", "getCloseLayoutHeight", "getContentViewLayoutId", "Lyx0/a;", "confirmData", "Loh5/f0;", "setConfirmData", "Lo60/r;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnConfirmDialogOpListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-comm_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OpenIMConfirmDialogView extends BaseDialogView {

    /* renamed from: p1, reason: collision with root package name */
    public TextView f68107p1;

    /* renamed from: q1, reason: collision with root package name */
    public TextView f68108q1;

    /* renamed from: r1, reason: collision with root package name */
    public ImageView f68109r1;

    /* renamed from: s1, reason: collision with root package name */
    public TextView f68110s1;

    /* renamed from: t1, reason: collision with root package name */
    public TextView f68111t1;

    /* renamed from: u1, reason: collision with root package name */
    public TextView f68112u1;

    /* renamed from: v1, reason: collision with root package name */
    public r f68113v1;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenIMConfirmDialogView(Context context, AttributeSet attributeSet) {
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
        this.f68107p1 = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.c_h);
        o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(R.id.c_c);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f68108q1 = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.c_b);
        o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = view.findViewById(R.id.f41888hr4);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f68109r1 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.hr6);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f68110s1 = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.hr5);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f68111t1 = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.f41887hr3);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f68112u1 = (TextView) viewFindViewById8;
        TextView textView = this.f68107p1;
        if (textView == null) {
            o.o("dialogTitle");
            throw null;
        }
        oj.o0(textView.getPaint(), 0.8f);
        TextView textView2 = this.f68108q1;
        if (textView2 == null) {
            o.o("confirmButton");
            throw null;
        }
        oj.o0(textView2.getPaint(), 0.8f);
        TextView textView3 = this.f68108q1;
        if (textView3 == null) {
            o.o("confirmButton");
            throw null;
        }
        textView3.setOnClickListener(new d(this));
        setOnCloseClickListener(new e(this));
        setCanceledOnTouchOutside(true);
        setEnableDialogScroll(false);
        setEnableScrollRightClose(true);
        setIsFixDialogHeight(true);
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public int getCloseLayoutHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.f36526d7);
    }

    @Override // com.tencent.mm.openim.ui.view.BaseDialogView
    public int getContentViewLayoutId() {
        return R.layout.boh;
    }

    public final void setConfirmData(a aVar) {
        CharSequence charSequence;
        TextView textView = this.f68110s1;
        if (textView == null) {
            o.o("nickNameTextView");
            throw null;
        }
        if (aVar == null || (charSequence = aVar.f440183a) == null) {
            charSequence = "";
        }
        textView.setText(charSequence);
        CharSequence charSequence2 = aVar != null ? aVar.f440184b : null;
        boolean z16 = true;
        if (charSequence2 == null || charSequence2.length() == 0) {
            TextView textView2 = this.f68111t1;
            if (textView2 == null) {
                o.o("openImDescWording");
                throw null;
            }
            textView2.setText("");
            TextView textView3 = this.f68111t1;
            if (textView3 == null) {
                o.o("openImDescWording");
                throw null;
            }
            textView3.setVisibility(4);
        } else {
            TextView textView4 = this.f68111t1;
            if (textView4 == null) {
                o.o("openImDescWording");
                throw null;
            }
            textView4.setText(charSequence2);
            TextView textView5 = this.f68111t1;
            if (textView5 == null) {
                o.o("openImDescWording");
                throw null;
            }
            textView5.setVisibility(0);
        }
        if (aVar != null) {
            String str = aVar.f440186d;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (z16) {
                TextView textView6 = this.f68112u1;
                if (textView6 == null) {
                    o.o("antispamTips");
                    throw null;
                }
                textView6.setVisibility(8);
            } else {
                TextView textView7 = this.f68112u1;
                if (textView7 == null) {
                    o.o("antispamTips");
                    throw null;
                }
                textView7.setText(str);
                TextView textView8 = this.f68112u1;
                if (textView8 == null) {
                    o.o("antispamTips");
                    throw null;
                }
                textView8.setVisibility(0);
            }
        }
        ImageView imageView = this.f68109r1;
        if (imageView != null) {
            u.a(imageView, aVar != null ? aVar.f440185c : null);
        } else {
            o.o("avatarImageView");
            throw null;
        }
    }

    public final void setOnConfirmDialogOpListener(r rVar) {
        this.f68113v1 = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIMConfirmDialogView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
    }
}
