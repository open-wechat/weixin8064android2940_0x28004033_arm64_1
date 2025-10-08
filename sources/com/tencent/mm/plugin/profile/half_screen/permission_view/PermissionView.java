package com.tencent.mm.plugin.profile.half_screen.permission_view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import cw3.q0;
import di5.a;
import hl.u;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import org.chromium.base.BaseSwitches;
import sf3.b;
import sf3.c;
import sf3.d;
import sf3.e;
import sf3.f;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0016\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u0012\u0006\u00104\u001a\u00020\u001e\u00a2\u0006\u0004\b5\u00106B\u001b\b\u0016\u0012\u0006\u00101\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u000102\u00a2\u0006\u0004\b5\u00107J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bR(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00028\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R*\u0010%\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u001e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010)\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001b\u0010/\u001a\u00020*8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\u00a8\u00068"}, d2 = {"Lcom/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView;", "Landroid/widget/LinearLayout;", "", BaseSwitches.V, "Loh5/f0;", "setTalkOnly", "setNotSee", "setNotAllowSee", "", "desc", "setHint", "Lkotlin/Function0;", "d", "Ldi5/a;", "getOnChange", "()Ldi5/a;", "setOnChange", "(Ldi5/a;)V", "onChange", "value", "e", "Z", "isOpenIM", "()Z", "setOpenIM", "(Z)V", "f", "getEnableChatOnly", "setEnableChatOnly", "enableChatOnly", "", "g", "I", "getPermission", "()I", "setPermission", "(I)V", "permission", "h", "getSex", "setSex", "sex", "Lhl/u;", "i", "Loh5/g;", "getUiBinding", "()Lhl/u;", "uiBinding", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class PermissionView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a onChange;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public boolean isOpenIM;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean enableChatOnly;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int permission;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int sex;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g uiBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PermissionView(Context context, AttributeSet attributeSet, Integer num, Integer num2) throws Resources.NotFoundException {
        super(context, attributeSet, num != null ? num.intValue() : 0, num2 != null ? num2.intValue() : 0);
        o.g(context, "context");
        this.onChange = e.f355711d;
        this.enableChatOnly = true;
        this.uiBinding = h.a(new f(this));
        LayoutInflater.from(context).inflate(R.layout.e1f, this);
        getUiBinding().g().setOnClickListener(new sf3.a(this));
        getUiBinding().h().setOnClickListener(new b(this));
        u uiBinding = getUiBinding();
        if (uiBinding.f262965d == null) {
            uiBinding.f262965d = (MMSwitchBtn) uiBinding.f262962a.findViewById(R.id.kdu);
        }
        MMSwitchBtn mMSwitchBtn = uiBinding.f262965d;
        mMSwitchBtn = mMSwitchBtn instanceof MMSwitchBtn ? mMSwitchBtn : null;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setSwitchListener(new c(this));
        }
        u uiBinding2 = getUiBinding();
        if (uiBinding2.f262968g == null) {
            uiBinding2.f262968g = (MMSwitchBtn) uiBinding2.f262962a.findViewById(R.id.f42506ke3);
        }
        MMSwitchBtn mMSwitchBtn2 = uiBinding2.f262968g;
        MMSwitchBtn mMSwitchBtn3 = mMSwitchBtn2 instanceof MMSwitchBtn ? mMSwitchBtn2 : null;
        if (mMSwitchBtn3 != null) {
            mMSwitchBtn3.setSwitchListener(new d(this));
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNotAllowSee(boolean z16) throws Resources.NotFoundException {
        setPermission(z16 ? this.permission | 1 : this.permission & (-2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNotSee(boolean z16) throws Resources.NotFoundException {
        setPermission(z16 ? this.permission | 2 : this.permission & (-3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTalkOnly(boolean z16) throws Resources.NotFoundException {
        setPermission(z16 ? this.permission | 8 : this.permission & (-9));
    }

    public final void d(d3 d3Var) throws Resources.NotFoundException {
        if (d3Var == null) {
            return;
        }
        if (d3Var.B2()) {
            setTalkOnly(true);
        } else {
            boolean zA2 = d3Var.A2();
            boolean zD1 = ((m2) q0.f()).d1(d3Var.h1(), 5L);
            if (zA2) {
                setNotAllowSee(true);
            }
            if (zD1) {
                setNotSee(true);
            }
        }
        this.sex = d3Var.I;
        setOpenIM(d3.d4(d3Var.h1()) && o.b("3552365301", d3Var.V0()));
    }

    public final void e() throws Resources.NotFoundException {
        int i16 = this.sex;
        if (i16 == 0 || i16 == 1) {
            u uiBinding = getUiBinding();
            if (uiBinding.f262964c == null) {
                uiBinding.f262964c = (TextView) uiBinding.f262962a.findViewById(R.id.kdv);
            }
            uiBinding.f262964c.setText(is4.a.r(getContext(), R.string.o9o));
            u uiBinding2 = getUiBinding();
            if (uiBinding2.f262969h == null) {
                uiBinding2.f262969h = (TextView) uiBinding2.f262962a.findViewById(R.id.f42507ke4);
            }
            uiBinding2.f262969h.setText(is4.a.r(getContext(), R.string.f48964o90));
        } else if (i16 == 2) {
            u uiBinding3 = getUiBinding();
            if (uiBinding3.f262964c == null) {
                uiBinding3.f262964c = (TextView) uiBinding3.f262962a.findViewById(R.id.kdv);
            }
            uiBinding3.f262964c.setText(is4.a.r(getContext(), R.string.o9n));
            u uiBinding4 = getUiBinding();
            if (uiBinding4.f262969h == null) {
                uiBinding4.f262969h = (TextView) uiBinding4.f262962a.findViewById(R.id.f42507ke4);
            }
            uiBinding4.f262969h.setText(is4.a.r(getContext(), R.string.o8z));
        }
        if (this.isOpenIM) {
            getUiBinding().h().setVisibility(8);
            getUiBinding().g().setVisibility(8);
            getUiBinding().a().setVisibility(8);
            View viewD = getUiBinding().d();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewD, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC = getUiBinding().c();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewC, arrayList2.toArray(), "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getUiBinding().b().setVisibility(0);
            getUiBinding().f().setVisibility(0);
            getUiBinding().e().setBackground(null);
        } else if (this.enableChatOnly) {
            getUiBinding().h().setVisibility(0);
            getUiBinding().g().setVisibility(0);
            getUiBinding().a().setVisibility(0);
            View viewD2 = getUiBinding().d();
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewD2, arrayList3.toArray(), "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewD2, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC2 = getUiBinding().c();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewC2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewC2, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getUiBinding().b().setVisibility(8);
            getUiBinding().e().setBackground(is4.a.i(getContext(), R.drawable.bfj));
            if ((this.permission & 8) != 0) {
                getUiBinding().f().setVisibility(8);
                u uiBinding5 = getUiBinding();
                if (uiBinding5.f262966e == null) {
                    uiBinding5.f262966e = (WeImageView) uiBinding5.f262962a.findViewById(R.id.n_y);
                }
                uiBinding5.f262966e.setVisibility(4);
                u uiBinding6 = getUiBinding();
                if (uiBinding6.f262976o == null) {
                    uiBinding6.f262976o = (WeImageView) uiBinding6.f262962a.findViewById(R.id.nxq);
                }
                uiBinding6.f262976o.setVisibility(0);
            } else {
                getUiBinding().f().setVisibility(0);
                u uiBinding7 = getUiBinding();
                if (uiBinding7.f262966e == null) {
                    uiBinding7.f262966e = (WeImageView) uiBinding7.f262962a.findViewById(R.id.n_y);
                }
                uiBinding7.f262966e.setVisibility(0);
                u uiBinding8 = getUiBinding();
                if (uiBinding8.f262976o == null) {
                    uiBinding8.f262976o = (WeImageView) uiBinding8.f262962a.findViewById(R.id.nxq);
                }
                uiBinding8.f262976o.setVisibility(8);
            }
        } else {
            getUiBinding().h().setVisibility(8);
            getUiBinding().g().setVisibility(8);
            getUiBinding().a().setVisibility(0);
            View viewD3 = getUiBinding().d();
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewD3, arrayList5.toArray(), "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewD3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewD3, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC3 = getUiBinding().c();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewC3, arrayList6.toArray(), "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewC3, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView", "updateUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            getUiBinding().b().setVisibility(8);
            getUiBinding().f().setVisibility(0);
            getUiBinding().e().setBackground(null);
        }
        int iF = is4.a.f(getContext(), R.dimen.f36506cn);
        getUiBinding().e().setPadding(0, iF, iF, iF);
        u uiBinding9 = getUiBinding();
        if (uiBinding9.f262965d == null) {
            uiBinding9.f262965d = (MMSwitchBtn) uiBinding9.f262962a.findViewById(R.id.kdu);
        }
        MMSwitchBtn mMSwitchBtn = uiBinding9.f262965d;
        if (!(mMSwitchBtn instanceof MMSwitchBtn)) {
            mMSwitchBtn = null;
        }
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck((this.permission & 1) == 1);
        }
        u uiBinding10 = getUiBinding();
        if (uiBinding10.f262968g == null) {
            uiBinding10.f262968g = (MMSwitchBtn) uiBinding10.f262962a.findViewById(R.id.f42506ke3);
        }
        MMSwitchBtn mMSwitchBtn2 = uiBinding10.f262968g;
        MMSwitchBtn mMSwitchBtn3 = mMSwitchBtn2 instanceof MMSwitchBtn ? mMSwitchBtn2 : null;
        if (mMSwitchBtn3 == null) {
            return;
        }
        mMSwitchBtn3.setCheck((this.permission & 2) == 2);
    }

    public final boolean getEnableChatOnly() {
        return this.enableChatOnly;
    }

    public final a getOnChange() {
        return this.onChange;
    }

    public final int getPermission() {
        return this.permission;
    }

    public final int getSex() {
        return this.sex;
    }

    public final u getUiBinding() {
        return (u) ((n) this.uiBinding).getValue();
    }

    public final void setEnableChatOnly(boolean z16) throws Resources.NotFoundException {
        this.enableChatOnly = z16;
        if (!z16) {
            setPermission(this.permission & (-9));
        } else {
            e();
            this.onChange.invoke();
        }
    }

    public final void setHint(String str) {
        if (str == null) {
            getUiBinding().b().setVisibility(8);
        } else {
            getUiBinding().b().setText(str);
            getUiBinding().b().setVisibility(0);
        }
    }

    public final void setOnChange(a aVar) {
        o.g(aVar, "<set-?>");
        this.onChange = aVar;
    }

    public final void setOpenIM(boolean z16) throws Resources.NotFoundException {
        this.isOpenIM = z16;
        if (z16) {
            setPermission(this.permission & 2);
        } else {
            e();
            this.onChange.invoke();
        }
    }

    public final void setPermission(int i16) throws Resources.NotFoundException {
        this.permission = i16;
        e();
        this.onChange.invoke();
    }

    public final void setSex(int i16) {
        this.sex = i16;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermissionView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, Integer.valueOf(i16), 0);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PermissionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
        o.g(context, "context");
    }
}
