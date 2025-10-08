package wm2;

import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import b32.k1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderHighLightTopicEditView;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes2.dex */
public final class c0 implements k1, w3 {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f393574d;

    /* renamed from: e, reason: collision with root package name */
    public final z3 f393575e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f393576f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f393577g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f393578h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f393579i;

    /* renamed from: m, reason: collision with root package name */
    public final String f393580m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f393581n;

    /* renamed from: o, reason: collision with root package name */
    public String f393582o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f393583p;

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c0(com.tencent.mm.ui.MMActivity r12, com.tencent.mm.ui.tools.z3 r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wm2.c0.<init>(com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.tools.z3):void");
    }

    public static final void a(c0 c0Var) {
        c0Var.f393575e.d();
        FinderHighLightTopicEditView finderHighLightTopicEditViewD = c0Var.d();
        String highlightTopic = c0Var.f393582o;
        finderHighLightTopicEditViewD.getClass();
        kotlin.jvm.internal.o.g(highlightTopic, "highlightTopic");
        finderHighLightTopicEditViewD.setVisibility(0);
        MMEditText mMEditText = finderHighLightTopicEditViewD.f123349f;
        mMEditText.setText(highlightTopic);
        mMEditText.requestFocus();
        mMEditText.setSelection(highlightTopic.length());
        c0Var.d().post(new x(c0Var));
    }

    public final void b() {
        this.f393575e.e();
        ((z3) ((oh5.n) this.f393576f).getValue()).d();
        this.f393574d.hideVKB();
        d().setVisibility(8);
        ViewGroup.LayoutParams layoutParams = d().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = 0;
        d().setLayoutParams(layoutParams2);
    }

    public final FinderJumperView c() {
        return (FinderJumperView) this.f393577g.getValue();
    }

    public final FinderHighLightTopicEditView d() {
        return (FinderHighLightTopicEditView) ((oh5.n) this.f393579i).getValue();
    }

    public final void e(String str) throws Resources.NotFoundException {
        m2.j("FinderHighlightTopicWidget", "setHighlightTopic highlightTopic" + str, null);
        this.f393582o = str;
        if (str.length() == 0) {
            c().b();
            return;
        }
        String string = this.f393574d.getResources().getString(R.string.m16, str);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        FinderJumperView finderJumperViewC = c();
        kotlin.jvm.internal.o.f(finderJumperViewC, "<get-chooseView>(...)");
        FinderJumperView.c(finderJumperViewC, string, false, 2, null);
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        ViewGroup.LayoutParams layoutParams = d().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        m2.j("FinderHighlightTopicWidget", "show: bottomMargin:" + layoutParams2.bottomMargin + " keyboardHeight:" + i16, null);
        if (layoutParams2.bottomMargin != i16) {
            z zVar = new z(this, i16);
            if (i16 != 0) {
                zVar.setDuration(200L);
            } else {
                zVar.setDuration(300L);
            }
            d().startAnimation(zVar);
        }
        d().setVisibility(0);
    }
}
