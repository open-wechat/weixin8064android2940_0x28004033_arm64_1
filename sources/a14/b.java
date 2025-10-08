package a14;

import a14.a;
import a14.b;
import android.content.Context;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.SnsLivePhotoMenuEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.cw;
import dx3.f;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import nz3.p;
import ph5.n0;
import tz3.e0;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public final int f567a;

    /* renamed from: c */
    public Context f569c;

    /* renamed from: e */
    public q84 f571e;

    /* renamed from: f */
    public q2 f572f;

    /* renamed from: g */
    public p f573g;

    /* renamed from: b */
    public final e0 f568b = new e0();

    /* renamed from: d */
    public final x0 f570d = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: h */
    public int f574h = -1;

    /* renamed from: i */
    public final SnsLivePhotoShareHelper$menuEventListener$1 f575i = new IListener<SnsLivePhotoMenuEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1
        public SnsLivePhotoShareHelper$menuEventListener$1(b0 b0Var) {
            super(b0Var);
            this.__eventId = -990186019;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            q84 q84Var;
            boolean z16;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
            SnsLivePhotoMenuEvent event = (SnsLivePhotoMenuEvent) iEvent;
            SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
            o.g(event, "event");
            cw cwVar = event.f52162g;
            int i16 = cwVar.f212518a;
            String str = cwVar.f212519b;
            SnsMethodCalculate.markStartTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            b bVar = this.f161844d;
            p pVar = bVar.f573g;
            SnsMethodCalculate.markEndTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            String strC1 = pVar != null ? pVar.c1() : null;
            int i17 = cwVar.f212520c;
            SnsMethodCalculate.markStartTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            p pVar2 = bVar.f573g;
            SnsMethodCalculate.markEndTimeMs("access$getInfo$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            if (pVar2 != null) {
                SnsMethodCalculate.markStartTimeMs("access$getMediaIndex$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                int i18 = bVar.f574h;
                SnsMethodCalculate.markEndTimeMs("access$getMediaIndex$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                SnsMethodCalculate.markStartTimeMs("getMediaByIndex", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                List listA = f.a(pVar2.m1());
                if (listA.isEmpty()) {
                    m2.e("MicroMsg.Improve.SnsInfo", "checkAndLoadThumb error,empty list", null);
                    SnsMethodCalculate.markEndTimeMs("getMediaByIndex", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                    q84Var = null;
                } else {
                    q84Var = (q84) n0.Y(listA, i18);
                    SnsMethodCalculate.markEndTimeMs("getMediaByIndex", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
                }
            } else {
                q84Var = null;
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hashCode());
            sb6.append(" menu local id[");
            sb6.append(str);
            sb6.append(" curLocalId: ");
            sb6.append(strC1);
            sb6.append(" opcode:");
            sb6.append(i16);
            sb6.append(" saveMediaIndex: ");
            sb6.append(i17);
            sb6.append(" mediaIndex: ");
            SnsMethodCalculate.markStartTimeMs("access$getMediaIndex$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            int i19 = bVar.f574h;
            SnsMethodCalculate.markEndTimeMs("access$getMediaIndex$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
            sb6.append(i19);
            sb6.append(" mediaId: ");
            sb6.append(q84Var != null ? q84Var.f408099d : null);
            m2.j("MicroMsg.SnsLivePhotoShareHelper", sb6.toString(), null);
            if (x8.D0(str, strC1)) {
                SnsMethodCalculate.markStartTimeMs("access$getMediaIndex$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                int i26 = bVar.f574h;
                SnsMethodCalculate.markEndTimeMs("access$getMediaIndex$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                if (i17 != i26) {
                    m2.j("MicroMsg.SnsLivePhotoShareHelper", "index is no equal", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
                } else {
                    if (q84Var != null) {
                        q2 q2VarD = l.d(y0.b(), null, null, new a(event, bVar, q84Var, null), 3, null);
                        SnsMethodCalculate.markStartTimeMs("access$setJob$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                        bVar.f572f = q2VarD;
                        SnsMethodCalculate.markEndTimeMs("access$setJob$p", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
                        z16 = true;
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
                        return z16;
                    }
                    m2.e("MicroMsg.SnsLivePhotoShareHelper", "media is null", null);
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
                }
            } else {
                m2.e("MicroMsg.SnsLivePhotoShareHelper", "local id is no equal", null);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
            }
            z16 = false;
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.util.livephoto.SnsLivePhotoShareHelper$menuEventListener$1");
            return z16;
        }
    };

    public b(int i16) {
        this.f567a = i16;
    }
}
