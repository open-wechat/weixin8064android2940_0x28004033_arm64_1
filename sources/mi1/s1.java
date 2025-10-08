package mi1;

import android.content.Intent;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.OnFragmentResumeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.vm;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class s1 extends com.tencent.mm.sdk.event.n {
    public s1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String stringExtra;
        Intent intent;
        OnFragmentResumeEvent event = (OnFragmentResumeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        vm vmVar = event.f51922g;
        if (vmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Fragment fragment = vmVar.f214382a;
        kotlin.jvm.internal.o.f(fragment, "fragment");
        String str = vmVar.f214383b;
        String str2 = str == null ? "" : str;
        String str3 = vmVar.f214384c;
        String str4 = str3 == null ? "" : str3;
        boolean z16 = vmVar.f214385d;
        long j16 = vmVar.f214386e;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_extra_info")) == null) {
            stringExtra = "";
        }
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            ni1.b bVar = (ni1.b) it.next();
            Intent intent2 = new Intent();
            intent2.putExtra("finder_extraInfo_key", stringExtra);
            oi1.g gVar = (oi1.g) bVar;
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = CdnLogic.kMediaTypeBeatificFile;
            messageObtainMessage.obj = h65.j.c(oi1.g.f319950a.j(fragment, str2, str4, z16, j16), intent2);
            q3VarN.sendMessage(messageObtainMessage);
            stringExtra = stringExtra;
            fragment = fragment;
        }
        return false;
    }
}
