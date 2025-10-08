package com.tencent.mm.plugin.account.ui;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/account/ui/VoicePhoneLanguageTipsUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-account_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes.dex */
public final class VoicePhoneLanguageTipsUI extends VASActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f69375n = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f69376e = oh5.h.a(new hi(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f69377f = oh5.h.a(new gi(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f69378g = oh5.h.a(new li(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f69379h = oh5.h.a(new oi(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f69380i = oh5.h.a(new ni(this));

    /* renamed from: m, reason: collision with root package name */
    public String f69381m = (String) ((Map.Entry) ph5.n0.Q0(vz0.z.f387278c.entrySet()).get(vz0.z.f387276a.a())).getKey();

    public final void L6() {
        Object value = ((oh5.n) this.f69379h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        vz0.y yVar = vz0.z.f387276a;
        ((TextView) value).setText((CharSequence) vz0.z.f387278c.get(this.f69381m));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dpk;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        L6();
        Object value = ((oh5.n) this.f69378g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ViewGroup) value).setOnClickListener(new ii(this));
        Object value2 = ((oh5.n) this.f69376e).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((WeButton) value2).setOnClickListener(new ji(this));
        Object value3 = ((oh5.n) this.f69377f).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((WeButton) value3).setOnClickListener(new ki(this));
        Object value4 = ((oh5.n) this.f69380i).getValue();
        kotlin.jvm.internal.o.f(value4, "getValue(...)");
        oj.p0(((TextView) value4).getPaint());
    }
}
