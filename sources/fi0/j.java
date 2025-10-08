package fi0;

import android.hardware.display.VirtualDisplay;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

/* loaded from: classes13.dex */
public final class j extends MediaProjection.Callback {

    /* renamed from: a */
    public final /* synthetic */ h0 f229470a;

    /* renamed from: b */
    public final /* synthetic */ h0 f229471b;

    /* renamed from: c */
    public final /* synthetic */ h0 f229472c;

    /* renamed from: d */
    public final /* synthetic */ h0 f229473d;

    public j(h0 h0Var, h0 h0Var2, h0 h0Var3, h0 h0Var4) {
        this.f229470a = h0Var;
        this.f229471b = h0Var2;
        this.f229472c = h0Var3;
        this.f229473d = h0Var4;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public void onStop() {
        List list;
        Iterator it;
        super.onStop();
        m2.j("FinderLiveScreenRecordHelper", "#createRecorder.mMediaProjection.registerCallback.onStop", null);
        h0 h0Var = this.f229470a;
        h hVar = (h) h0Var.f292782d;
        if (hVar != null && (list = hVar.f229453l) != null && (it = list.iterator()) != null) {
            while (it.hasNext()) {
                ((di5.a) it.next()).invoke();
            }
        }
        h0 h0Var2 = this.f229471b;
        VirtualDisplay virtualDisplay = (VirtualDisplay) h0Var2.f292782d;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        h0Var2.f292782d = null;
        h0 h0Var3 = this.f229472c;
        AudioRecord audioRecord = (AudioRecord) h0Var3.f292782d;
        if (audioRecord != null) {
            audioRecord.release();
        }
        h0Var3.f292782d = null;
        h0 h0Var4 = this.f229473d;
        q2 q2Var = (q2) h0Var4.f292782d;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        h0Var4.f292782d = null;
        h0Var.f292782d = null;
        s.f229505b = null;
    }
}
