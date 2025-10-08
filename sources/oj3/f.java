package oj3;

import bk3.i;
import bk3.m;
import bk3.t;
import bk3.u;
import bk3.v;
import bk3.w;
import bk3.x;
import c75.s;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import java.util.List;
import jk3.h;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes12.dex */
public final class f extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(s itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data);
        o.g(itemConvertFactory, "itemConvertFactory");
        o.g(data, "data");
    }

    @Override // oj3.c
    public List E0(List audios) {
        Integer numC;
        Integer numC2;
        o.g(audios, "audios");
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : audios) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            AudioCacheInfo audioCacheInfo = (AudioCacheInfo) obj;
            if (audioCacheInfo.f146507s || (((numC = audioCacheInfo.c()) != null && numC.intValue() == 1) || ((numC2 = audioCacheInfo.c()) != null && numC2.intValue() == 3))) {
                arrayList.add(new m(audioCacheInfo));
            } else {
                Integer numC3 = audioCacheInfo.c();
                if (numC3 != null && numC3.intValue() == 5) {
                    arrayList.add(new i());
                }
            }
            i16 = i17;
        }
        return arrayList;
    }

    @Override // oj3.c
    public void O0(String musicKey, u newStatus) {
        o.g(musicKey, "musicKey");
        o.g(newStatus, "newStatus");
        int iF0 = F0(musicKey);
        newStatus.toString();
        if (iF0 >= 0) {
            Object obj = this.H.get(iF0);
            m mVar = obj instanceof m ? (m) obj : null;
            if (o.b(newStatus, v.f16859a) ? true : o.b(newStatus, w.f16860a)) {
                if (mVar != null) {
                    mVar.f16845i = new jk3.f(null, 1, null);
                }
            } else if (o.b(newStatus, x.f16861a)) {
                if (mVar != null) {
                    mVar.f16845i = new h(null, 1, null);
                }
            } else if ((newStatus instanceof t) && mVar != null) {
                jk3.i iVar = ((t) newStatus).f16858a;
                o.g(iVar, "<set-?>");
                mVar.f16845i = iVar;
            }
            if (mVar != null) {
                mVar.f16838e = newStatus;
            }
            notifyItemChanged(iF0, newStatus);
        }
    }
}
