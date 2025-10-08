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
import oh5.f0;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h0 f229487d;

    /* renamed from: e */
    public final /* synthetic */ h0 f229488e;

    /* renamed from: f */
    public final /* synthetic */ h0 f229489f;

    /* renamed from: g */
    public final /* synthetic */ h0 f229490g;

    /* renamed from: h */
    public final /* synthetic */ h0 f229491h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(h0 h0Var, h0 h0Var2, h0 h0Var3, h0 h0Var4, h0 h0Var5) {
        super(1);
        this.f229487d = h0Var;
        this.f229488e = h0Var2;
        this.f229489f = h0Var3;
        this.f229490g = h0Var4;
        this.f229491h = h0Var5;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List list;
        Iterator it;
        String from = (String) obj;
        kotlin.jvm.internal.o.g(from, "from");
        m2.j("FinderLiveScreenRecordHelper", "#invokeToStop call. from=".concat(from), null);
        ((MediaProjection) this.f229487d.f292782d).stop();
        h0 h0Var = this.f229488e;
        h hVar = (h) h0Var.f292782d;
        if (hVar != null && (list = hVar.f229453l) != null && (it = list.iterator()) != null) {
            while (it.hasNext()) {
                ((di5.a) it.next()).invoke();
            }
        }
        h0 h0Var2 = this.f229489f;
        VirtualDisplay virtualDisplay = (VirtualDisplay) h0Var2.f292782d;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        h0Var2.f292782d = null;
        h0 h0Var3 = this.f229490g;
        AudioRecord audioRecord = (AudioRecord) h0Var3.f292782d;
        if (audioRecord != null) {
            audioRecord.release();
        }
        h0Var3.f292782d = null;
        h0 h0Var4 = this.f229491h;
        q2 q2Var = (q2) h0Var4.f292782d;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        h0Var4.f292782d = null;
        h0Var.f292782d = null;
        s.f229505b = null;
        return f0.f319900a;
    }
}
