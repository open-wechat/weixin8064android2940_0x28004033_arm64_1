package bs0;

import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import com.tencent.mm.mj_template.sns.compose.widget.e1;
import com.tencent.mm.sdk.platformtools.m2;
import j1.p4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.ow5;
import wq4.pw5;
import wq4.v64;
import wq4.w64;

/* loaded from: classes6.dex */
public final /* synthetic */ class g extends kotlin.jvm.internal.m implements di5.l {
    public g(Object obj) {
        super(1, obj, MMMusicManager.class, "selectMusic", "selectMusic(Ljava/lang/Object;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object p06) {
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        Object next;
        kotlin.jvm.internal.o.g(p06, "p0");
        MMMusicManager mMMusicManager = (MMMusicManager) this.receiver;
        mMMusicManager.getClass();
        e1 e1Var = p06 instanceof e1 ? (e1) p06 : null;
        oh5.f0 f0Var3 = oh5.f0.f319900a;
        if (e1Var != null) {
            p4 p4Var = (p4) mMMusicManager.f65639g;
            String musicID = ((MJMusicInfo) p4Var.getValue()).getMusicID();
            ow5 ow5Var = (ow5) e1Var.f65831a;
            if (kotlin.jvm.internal.o.b(musicID, ow5Var.f406854d)) {
                m2.s("MicroMsg.MMMusicManager", "selectMusic: current play music is " + ow5Var.f406854d + ", no need to switch", null);
                f0Var = f0Var3;
            } else {
                p4 p4Var2 = (p4) mMMusicManager.f65638f;
                Iterator it = ((Iterable) p4Var2.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(((MJMusicInfo) next).getMusicID(), ow5Var.f406854d)) {
                        break;
                    }
                }
                if (next != null) {
                    m2.j("MicroMsg.MMMusicManager", "selectMusic: contains " + ow5Var.f406854d, null);
                    f0Var = f0Var3;
                } else {
                    List list = mMMusicManager.f65641i;
                    ArrayList arrayList = (ArrayList) list;
                    Iterator it5 = arrayList.iterator();
                    int i16 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i16 = -1;
                            break;
                        }
                        if (kotlin.jvm.internal.o.b(String.valueOf(((v64) it5.next()).f412285d), ((MJMusicInfo) p4Var.getValue()).getMusicID())) {
                            break;
                        }
                        i16++;
                    }
                    int i17 = i16 + 1;
                    v64 v64Var = new v64();
                    String music_id = ow5Var.f406854d;
                    kotlin.jvm.internal.o.f(music_id, "music_id");
                    Integer numG = wk5.h0.g(music_id);
                    v64Var.f412285d = numG != null ? numG.intValue() : 0;
                    v64Var.f412290i = ow5Var.f406857g;
                    v64Var.f412291m.add(ow5Var.f406858h);
                    v64Var.f412288g = ow5Var.f406855e;
                    LinkedList linkedList = v64Var.f412292n;
                    LinkedList lyrics = ow5Var.f406859i;
                    kotlin.jvm.internal.o.f(lyrics, "lyrics");
                    f0Var = f0Var3;
                    ArrayList arrayList2 = new ArrayList(ph5.d0.q(lyrics, 10));
                    for (Iterator it6 = lyrics.iterator(); it6.hasNext(); it6 = it6) {
                        pw5 pw5Var = (pw5) it6.next();
                        w64 w64Var = new w64();
                        w64Var.f413189e = pw5Var.f407721e;
                        w64Var.f413188d = pw5Var.f407720d;
                        arrayList2.add(w64Var);
                    }
                    linkedList.addAll(arrayList2);
                    arrayList.add(i17, v64Var);
                    ArrayList arrayList3 = new ArrayList(ph5.d0.q(list, 10));
                    Iterator it7 = ((ArrayList) list).iterator();
                    while (it7.hasNext()) {
                        v64 v64Var2 = (v64) it7.next();
                        String strValueOf = String.valueOf(v64Var2.f412285d);
                        String str = v64Var2.f412290i;
                        LinkedList singer_name = v64Var2.f412291m;
                        kotlin.jvm.internal.o.f(singer_name, "singer_name");
                        String strE0 = ph5.n0.e0(singer_name, null, null, null, 0, null, null, 63, null);
                        MJTime mJTime = new MJTime();
                        LinkedList lyrics2 = v64Var2.f412292n;
                        kotlin.jvm.internal.o.f(lyrics2, "lyrics");
                        ArrayList arrayList4 = new ArrayList(ph5.d0.q(lyrics2, 10));
                        Iterator it8 = lyrics2.iterator();
                        while (it8.hasNext()) {
                            arrayList4.add(new MJLyricInfo(null, null, ((w64) it8.next()).f413189e, null));
                        }
                        arrayList3.add(new MJMusicInfo(strValueOf, str, strE0, mJTime, arrayList4.toArray(new MJLyricInfo[0])));
                    }
                    p4Var2.setValue(arrayList3);
                    Map map = mMMusicManager.f65646q.f223360k;
                    String music_id2 = ow5Var.f406854d;
                    kotlin.jvm.internal.o.f(music_id2, "music_id");
                    map.put(music_id2, Long.valueOf(e1Var.f65832b));
                }
                String music_id3 = ow5Var.f406854d;
                kotlin.jvm.internal.o.f(music_id3, "music_id");
                mMMusicManager.a(music_id3);
            }
            f0Var2 = f0Var;
        } else {
            f0Var = f0Var3;
            f0Var2 = null;
        }
        if (f0Var2 == null) {
            m2.e("MicroMsg.MMMusicManager", "selectMusic: obj is not valued type", null);
        }
        return f0Var;
    }
}
