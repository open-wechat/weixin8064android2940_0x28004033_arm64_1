package urgen.ur_0025;

import b94.j0;
import b94.o0;
import b94.u;
import b94.u0;
import b94.v0;
import b94.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.ByteBuffer;
import h74.c;
import h74.o;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000b\u0010\fJ4\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0007\u00a8\u0006\r"}, d2 = {"Lurgen/ur_0025/URS_B9FC;", "", "Lcom/tencent/unit_rc/BaseObjectDef;", "buffer", "callback", "", "sampleRate", "audioFormat", "channels", "Loh5/f0;", "UR_F96B", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes15.dex */
public final class URS_B9FC {
    public static final URS_B9FC INSTANCE = new URS_B9FC();

    private URS_B9FC() {
    }

    public static final void UR_F96B(BaseObjectDef baseObjectDef, BaseObjectDef baseObjectDef2, int i16, int i17, int i18) {
        o0 o0Var;
        u0 u0Var = v0.f13516r;
        j0 j0Var = (j0) baseObjectDef2;
        if (j0Var == null) {
            o0Var = null;
        } else {
            if (j0Var instanceof v0) {
            }
            o0Var = new o0(j0Var);
        }
        u uVar = (u) baseObjectDef;
        o oVar = (o) x.a();
        if (i16 != oVar.f259704d || i18 != oVar.f259705e) {
            m2.s("MicroMsg.AudioRecorderImpl", "sampleRate or channelCnt mismatched", null);
        }
        kotlin.jvm.internal.o.e(uVar, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.audiochat.AudioRecorderBufferImpl");
        ByteBuffer byteBuffer = ((c) uVar).f259686g;
        if (byteBuffer == null || o0Var == null) {
            return;
        }
        o0Var.invoke(byteBuffer);
    }
}
