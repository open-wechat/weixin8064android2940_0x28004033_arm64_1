package oj3;

import bk3.g;
import bk3.i;
import c75.s;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes12.dex */
public final class e extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(s itemConvertFactory, ArrayList data) {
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
                arrayList.add(new g(audioCacheInfo));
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
}
