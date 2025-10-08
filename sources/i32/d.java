package i32;

import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import f12.s1;
import g32.s2;
import j42.i0;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import pp2.a7;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class d implements k {
    @Override // i32.k
    public boolean a(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean b(com.tencent.mm.plugin.finder.feed.model.e loadedInfo, int i16) {
        o.g(loadedInfo, "loadedInfo");
        return false;
    }

    @Override // i32.k
    public boolean c(s2 resp, int i16, int i17) {
        jp1 liveInfo;
        String string;
        o.g(resp, "resp");
        if (resp.d().f235667f <= 0) {
            m2.j("FinderLiveIPUrlInterceptor", "onIntercept: error, startRequestTs=" + resp.d().f235667f, null);
            return false;
        }
        LinkedList list = resp.getList(1);
        if (list != null) {
            ArrayList<FinderObject> arrayList = new ArrayList();
            for (Object obj : list) {
                FinderObject finderObject = (FinderObject) obj;
                o.d(finderObject);
                if (i0.i(finderObject) == 9) {
                    arrayList.add(obj);
                }
            }
            for (FinderObject finderObject2 : arrayList) {
                jp1 liveInfo2 = finderObject2.getLiveInfo();
                String string2 = liveInfo2 != null ? liveInfo2.getString(3) : null;
                if (!(string2 == null || string2.length() == 0) && (liveInfo = finderObject2.getLiveInfo()) != null) {
                    a7 a7Var = (a7) n0.c(a7.class);
                    jp1 liveInfo3 = finderObject2.getLiveInfo();
                    if (liveInfo3 == null || (string = liveInfo3.getString(3)) == null) {
                        string = "";
                    }
                    liveInfo.set(3, ((s1) a7Var).da("FinderStream", string, resp.d().f235667f));
                }
            }
        }
        return false;
    }
}
