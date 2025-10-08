package bs0;

import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_template.album_template.multi_template.MMMusicManager;
import j1.p4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import wq4.s64;
import wq4.v64;
import wq4.w64;

/* loaded from: classes6.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f17619d;

    /* renamed from: e */
    public final /* synthetic */ MMMusicManager f17620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMMusicManager mMMusicManager, Continuation continuation) {
        super(2, continuation);
        this.f17620e = mMMusicManager;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f17620e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objG;
        LinkedList<v64> linkedList;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f17619d;
        MMMusicManager mMMusicManager = this.f17620e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            List list = mMMusicManager.f65637e;
            long j16 = mMMusicManager.f65643n;
            this.f17619d = 1;
            objG = kotlinx.coroutines.l.g(p1.f293216c, new is0.a(list, 60000L, 10L, j16, 10, null), this);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        s64 s64Var = (s64) objG;
        ArrayList arrayList = (ArrayList) mMMusicManager.f65641i;
        arrayList.clear();
        LinkedList linkedList2 = s64Var != null ? s64Var.f409624e : null;
        List<MJMusicInfo> arrayList2 = ph5.p0.f327427d;
        if (linkedList2 == null) {
            linkedList2 = arrayList2;
        }
        arrayList.addAll(linkedList2);
        mMMusicManager.f65643n = s64Var != null ? s64Var.f409623d : 0L;
        if (s64Var != null && (linkedList = s64Var.f409624e) != null) {
            arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            for (v64 v64Var : linkedList) {
                String strValueOf = String.valueOf(v64Var.f412285d);
                String str = v64Var.f412290i;
                LinkedList singer_name = v64Var.f412291m;
                kotlin.jvm.internal.o.f(singer_name, "singer_name");
                String strE0 = ph5.n0.e0(singer_name, null, null, null, 0, null, null, 63, null);
                MJTime mJTime = new MJTime();
                LinkedList lyrics = v64Var.f412292n;
                kotlin.jvm.internal.o.f(lyrics, "lyrics");
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(lyrics, 10));
                Iterator it = lyrics.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new MJLyricInfo(null, null, ((w64) it.next()).f413189e, null));
                }
                arrayList2.add(new MJMusicInfo(strValueOf, str, strE0, mJTime, arrayList3.toArray(new MJLyricInfo[0])));
            }
        }
        ((p4) mMMusicManager.f65638f).setValue(arrayList2);
        for (MJMusicInfo mJMusicInfo : arrayList2) {
            Map map = mMMusicManager.f65646q.f223360k;
            String musicID = mJMusicInfo.getMusicID();
            kotlin.jvm.internal.o.f(musicID, "getMusicID(...)");
            map.put(musicID, new Long(mMMusicManager.f65643n));
        }
        if (!arrayList2.isEmpty()) {
            ((p4) mMMusicManager.f65639g).setValue(ph5.n0.V(arrayList2));
        }
        return oh5.f0.f319900a;
    }
}
