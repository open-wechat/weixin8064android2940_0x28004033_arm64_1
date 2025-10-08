package vi2;

import android.app.ProgressDialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes3.dex */
public final class o extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f382319d;

    /* renamed from: e, reason: collision with root package name */
    public b32.s1 f382320e;

    /* renamed from: f, reason: collision with root package name */
    public final int f382321f;

    /* renamed from: g, reason: collision with root package name */
    public ProgressDialog f382322g;

    /* renamed from: h, reason: collision with root package name */
    public o9.i f382323h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f382319d = "";
        this.f382321f = 3;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        Window window;
        View decorView;
        Window window2;
        String strE = np2.c.e(getActivity());
        this.f382319d = strE;
        if (!x8.K0(strE)) {
            this.f382320e = b32.h.f11556a.b(this.f382319d);
        }
        b32.s1 s1Var = this.f382320e;
        long j16 = s1Var != null ? s1Var.field_additionalFlag : 0L;
        boolean z16 = (64 & j16) > 0;
        boolean z17 = (128 & j16) > 0;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_AD_COMMENT_APPLY_DIALOG_SHOW_COUNT_INT_SYNC;
        int iR = r2VarD.r(y2Var, 0);
        StringBuilder sb6 = new StringBuilder("checkShowApplyDialog extFlag=");
        sb6.append(j16);
        sb6.append(" isAlreadyJoin=");
        sb6.append(z16);
        sb6.append(" isAdCheckPass=");
        sb6.append(z17);
        sb6.append(" dialogShowCount=");
        sb6.append(iR);
        sb6.append(" showMaxCount=");
        int i16 = this.f382321f;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PostAdCommentApplyUIC", sb6.toString(), null);
        if (z16 || !z17 || iR >= i16) {
            return;
        }
        if (this.f382323h == null) {
            View viewInflate = ad.b(getContext()).inflate(R.layout.b5i, (ViewGroup) null, false);
            o9.i iVar = new o9.i(getContext(), R.style.do_res_0x7f1100fe);
            this.f382323h = iVar;
            iVar.setContentView(viewInflate);
            o9.i iVar2 = this.f382323h;
            if (iVar2 != null && (window2 = iVar2.getWindow()) != null) {
                window2.setDimAmount(0.5f);
            }
            o9.i iVar3 = this.f382323h;
            if (iVar3 != null && (window = iVar3.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.setBackgroundResource(R.drawable.ayr);
            }
            o9.i iVar4 = this.f382323h;
            if (iVar4 != null) {
                iVar4.setOnDismissListener(new n(this));
            }
            kotlin.jvm.internal.o.d(viewInflate);
            View viewFindViewById = viewInflate.findViewById(R.id.e9j);
            View viewFindViewById2 = viewInflate.findViewById(R.id.e9k);
            CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.e9l);
            NeatTextView neatTextView = (NeatTextView) viewInflate.findViewById(R.id.e9o);
            fk2.x1 x1Var = fk2.x1.f230685a;
            kotlin.jvm.internal.o.d(viewFindViewById);
            fk2.x1.l(x1Var, viewFindViewById, "join_original_split", 0, 0, null, null, 60, null);
            viewFindViewById.setOnClickListener(new i(this));
            kotlin.jvm.internal.o.d(viewFindViewById2);
            fk2.x1.l(x1Var, viewFindViewById2, "nojoin_original_split", 0, 0, null, null, 60, null);
            viewFindViewById2.setOnClickListener(new j(this));
            checkBox.setOnCheckedChangeListener(new k(this, viewFindViewById));
            String string = getContext().getResources().getString(R.string.cjv);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = getContext().getResources().getString(R.string.cjw, string);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            SpannableString spannableString = new SpannableString(string2);
            int I = wk5.n0.I(string2, string, 0, false, 6, null);
            spannableString.setSpan(new rj(string2, getContext().getResources().getColor(R.color.Link_100), getContext().getResources().getColor(R.color.a9e), false, false, new l(this)), I, string.length() + I, 17);
            neatTextView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(getContext()));
            neatTextView.b(spannableString);
            neatTextView.setOnClickListener(new m(checkBox));
            o9.i iVar5 = this.f382323h;
            if (iVar5 != null) {
                iVar5.show();
            }
        }
        rg0.j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
    }
}
