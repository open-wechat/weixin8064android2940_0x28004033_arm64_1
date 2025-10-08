package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class cc extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f151447d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f151448e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f151447d = "";
        this.f151448e = oh5.h.a(new bc(this));
    }

    public final void I3(TextView textView, int i16, di5.a aVar) throws Resources.NotFoundException {
        String string = getString(i16);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new ac(aVar), 0, string.length(), 18);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        textView.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0(baseMvvmActivityC3 != null ? baseMvvmActivityC3.getContext() : null));
        textView.setClickable(true);
        textView.setText(spannableStringBuilder);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ebh;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        BaseMvvmActivity baseMvvmActivityC3;
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailVerifyUI", "onActivityResult requestCode: " + i16 + ", resultCode: " + i17, null);
        if (i16 != 1 || (baseMvvmActivityC3 = C3()) == null) {
            return;
        }
        baseMvvmActivityC3.finish();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        this.f151447d = getIntent().getStringExtra("verify_email_address");
        long jT = rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_SETTING_EMAIL_VERIFY_SEND_TIME_LONG, 0L);
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.SettingsEmailVerifyUI", "isVerifyEmailOverTime curTime: " + com.tencent.mm.sdk.platformtools.x8.i1() + ", lastTime: " + jT, null);
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.setMMTitle("");
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 != null) {
            baseMvvmActivityC32.setActionbarColor(getColor(R.color.aaw));
        }
        BaseMvvmActivity baseMvvmActivityC33 = C3();
        if (baseMvvmActivityC33 != null) {
            baseMvvmActivityC33.setBackBtn(new xb(this), R.raw.actionbar_icon_dark_back);
        }
        oh5.g gVar = this.f151448e;
        hl.p2 p2Var = (hl.p2) ((oh5.n) gVar).getValue();
        if (p2Var.f262860c == null) {
            p2Var.f262860c = (WeImageView) p2Var.f262858a.findViewById(R.id.u3u);
        }
        p2Var.f262860c.setImageResource(R.raw.email_regular);
        hl.p2 p2Var2 = (hl.p2) ((oh5.n) gVar).getValue();
        if (p2Var2.f262861d == null) {
            p2Var2.f262861d = (TextView) p2Var2.f262858a.findViewById(R.id.u3v);
        }
        TextView textView = p2Var2.f262861d;
        textView.setText(textView.getContext().getString(R.string.o76, this.f151447d));
        hl.p2 p2Var3 = (hl.p2) ((oh5.n) gVar).getValue();
        if (p2Var3.f262859b == null) {
            p2Var3.f262859b = (TextView) p2Var3.f262858a.findViewById(R.id.sfe);
        }
        TextView textView2 = p2Var3.f262859b;
        kotlin.jvm.internal.o.d(textView2);
        I3(textView2, R.string.f48822o74, new yb(this));
        hl.p2 p2Var4 = (hl.p2) ((oh5.n) gVar).getValue();
        if (p2Var4.f262862e == null) {
            p2Var4.f262862e = (TextView) p2Var4.f262858a.findViewById(R.id.tsg);
        }
        TextView textView3 = p2Var4.f262862e;
        kotlin.jvm.internal.o.d(textView3);
        I3(textView3, R.string.in8, new zb(this));
    }
}
