package jm3;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.ringtone.uic.c3;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f281254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cm3.i f281255e;

    public c(d dVar, cm3.i iVar) {
        this.f281254d = dVar;
        this.f281255e = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout$refreshCommonRingBackInfo$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d dVar = this.f281254d;
        cm3.i iVar = dVar.f281263h;
        boolean z16 = false;
        if (iVar != null && iVar.f25289n) {
            z16 = true;
        }
        if (!z16) {
            cm3.i iVar2 = this.f281255e;
            if (iVar2.j()) {
                Context context = dVar.f281262g;
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                c1 c1VarA = zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.ringtone.uic.v.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((com.tencent.mm.plugin.ringtone.uic.v) c1VarA).E3(this.f281255e, 39, 22, (56 & 8) != 0 ? 0L : 0L, (56 & 16) != 0 ? "" : null, (56 & 32) != 0 ? 0 : 0);
                Context context2 = dVar.f281262g;
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((c3) zVar2.a((AppCompatActivity) context2).a(c3.class)).B3(iVar2, "");
            } else {
                g.a(dVar, e.f281267d, null, 2, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/widget/CommonRingtoneLayout$refreshCommonRingBackInfo$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
