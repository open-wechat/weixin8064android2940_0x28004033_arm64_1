package tl3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f365541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f365542e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i16, Activity activity) {
        super(0);
        this.f365541d = i16;
        this.f365542e = activity;
    }

    @Override // di5.a
    public Object invoke() {
        dm3.a.a(1L, "", 0L);
        Intent intent = new Intent();
        intent.putExtra("ringtone_channel", this.f365541d);
        intent.setClass(this.f365542e, RingtoneHistoryUI.class);
        Activity activity = this.f365542e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion$enterRingtoneHistoryUI$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion$enterRingtoneHistoryUI$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return oh5.f0.f319900a;
    }
}
