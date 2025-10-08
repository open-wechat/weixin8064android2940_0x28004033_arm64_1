package tl3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSelectUI;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f365543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365544e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f365545f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cm3.i f365546g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f365547h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f365548i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(int i16, int i17, String str, cm3.i iVar, Activity activity, boolean z16) {
        super(0);
        this.f365543d = i16;
        this.f365544e = i17;
        this.f365545f = str;
        this.f365546g = iVar;
        this.f365547h = activity;
        this.f365548i = z16;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        intent.putExtra("ringtone_caller", this.f365543d);
        intent.putExtra("ringtone_channel", this.f365544e);
        intent.putExtra("exclusvie_name", this.f365545f);
        cm3.i iVar = this.f365546g;
        intent.putExtra("ringtone_select_ringtone", iVar != null ? iVar.n() : null);
        intent.setClass(this.f365547h, RingtoneSelectUI.class);
        if (this.f365548i) {
            intent.addFlags(TPMediaCodecProfileLevel.HEVCHighTierLevel62);
            Activity activity = this.f365547h;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion$enterRingtoneSelectUI$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion$enterRingtoneSelectUI$1", "invoke", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Activity activity2 = this.f365547h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(5);
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.k(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion$enterRingtoneSelectUI$1", "invoke", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        return oh5.f0.f319900a;
    }
}
