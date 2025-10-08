package to2;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import sf2.j5;
import wq4.af2;
import wq4.al2;
import wq4.at0;

/* loaded from: classes2.dex */
public final class s extends androidx.lifecycle.c1 {

    /* renamed from: d */
    public final sf2.l1 f366358d;

    /* renamed from: e */
    public final af2 f366359e;

    /* renamed from: f */
    public final al2 f366360f;

    /* renamed from: g */
    public final FinderTimelineFeedLoader f366361g;

    /* renamed from: h */
    public final String f366362h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f366363i;

    /* renamed from: m */
    public boolean f366364m;

    /* renamed from: n */
    public boolean f366365n;

    /* renamed from: o */
    public final oh5.g f366366o;

    /* renamed from: p */
    public final Object f366367p;

    /* renamed from: q */
    public int f366368q;

    /* renamed from: r */
    public final int f366369r;

    /* renamed from: s */
    public final androidx.lifecycle.j0 f366370s;

    public s(sf2.l1 item, af2 af2Var, al2 contextObj, FinderTimelineFeedLoader finderTimelineFeedLoader, int i16, kotlin.jvm.internal.i iVar) {
        af2Var = (i16 & 2) != 0 ? item.getFeedObject().getFinderObject().getPlace_holder_info() : af2Var;
        finderTimelineFeedLoader = (i16 & 8) != 0 ? null : finderTimelineFeedLoader;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f366358d = item;
        this.f366359e = af2Var;
        this.f366360f = contextObj;
        this.f366361g = finderTimelineFeedLoader;
        this.f366362h = "Finder." + s.class.getSimpleName() + "_@" + hashCode();
        this.f366366o = oh5.h.a(r.f366344d);
        this.f366367p = new Object();
        this.f366368q = -1;
        this.f366369r = 3;
        this.f366370s = new androidx.lifecycle.j0(new DataBuffer(null, 1, null));
    }

    public final void A3(int i16) {
        DataBuffer dataBuffer;
        this.f366368q = i16;
        if (this.f366365n || this.f366364m || (dataBuffer = (DataBuffer) this.f366370s.getValue()) == null || i16 < dataBuffer.size() - this.f366369r) {
            return;
        }
        this.f366365n = true;
        D3();
    }

    public final String B3() {
        at0 at0Var;
        sf2.l1 item = this.f366358d;
        Object objX = null;
        if (item instanceof sf2.l1) {
            kotlin.jvm.internal.o.g(item, "item");
            long itemId = item.getItemId();
            af2 place_holder_info = item.getFeedObject().getFinderObject().getPlace_holder_info();
            if (place_holder_info != null && (at0Var = (at0) place_holder_info.getCustom(11)) != null) {
                objX = Integer.valueOf(at0Var.getInteger(0));
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(itemId);
            sb6.append('_');
            sb6.append(objX);
            objX = sb6.toString();
        }
        if (objX == null) {
            objX = x8.X(16);
        }
        return String.valueOf(objX);
    }

    public final void C3(List list) {
        HashSet hashSet;
        synchronized (this.f366367p) {
            List listV = vk5.d0.v(vk5.d0.q(vk5.d0.n(vk5.d0.i(ph5.n0.H(list), new m(this)), n.f366303d), new o(this)));
            ArrayList arrayList = new ArrayList(ph5.d0.q(listV, 10));
            Iterator it = listV.iterator();
            while (it.hasNext()) {
                arrayList.add(dl2.t.f214868a.p((FinderItem) it.next()));
            }
            DataBuffer dataBuffer = (DataBuffer) this.f366370s.getValue();
            if (dataBuffer != null) {
                hashSet = new HashSet();
                Iterator<T> it5 = dataBuffer.iterator();
                while (it5.hasNext()) {
                    hashSet.add(Long.valueOf(((j5) it5.next()).getItemId()));
                }
            } else {
                hashSet = new HashSet();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!hashSet.contains(Long.valueOf(((BaseFinderFeed) obj).getItemId()))) {
                    arrayList2.add(obj);
                }
            }
            DataBuffer dataBuffer2 = (DataBuffer) this.f366370s.getValue();
            if (dataBuffer2 != null) {
                dataBuffer2.addAll(arrayList2);
            } else {
                dataBuffer2 = null;
            }
            this.f366370s.postValue(dataBuffer2);
        }
    }

    public final boolean D3() {
        String string;
        at0 at0Var;
        at0 at0Var2;
        FinderObject finderObject;
        at0 at0Var3;
        int integer = 0;
        if (this.f366364m) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("requestMoreFeedData columnid:");
        af2 af2Var = this.f366359e;
        sb6.append((af2Var == null || (at0Var3 = (at0) af2Var.getCustom(11)) == null) ? null : Integer.valueOf(at0Var3.getInteger(0)));
        com.tencent.mm.sdk.platformtools.m2.j(this.f366362h, sb6.toString(), null);
        oh5.l lVarC3 = ((c0) d05.u.f207372a.e(w6.class).a(c0.class)).C3();
        ap.i iVar = (ap.i) bv4.n0.c(ap.i.class);
        al2 al2Var = this.f366360f;
        int integer2 = al2Var.getInteger(5);
        FinderTimelineFeedLoader finderTimelineFeedLoader = this.f366361g;
        com.tencent.mm.protobuf.g lastBuffer = finderTimelineFeedLoader != null ? finderTimelineFeedLoader.getLastBuffer() : null;
        com.tencent.mm.protobuf.g gVar = this.f366363i;
        long id6 = (af2Var == null || (finderObject = (FinderObject) af2Var.getCustom(7)) == null) ? 0L : finderObject.getId();
        float fFloatValue = ((Number) lVarC3.f319908e).floatValue();
        float fFloatValue2 = ((Number) lVarC3.f319907d).floatValue();
        if (af2Var != null && (at0Var2 = (at0) af2Var.getCustom(11)) != null) {
            integer = at0Var2.getInteger(0);
        }
        int i16 = integer;
        if (af2Var == null || (at0Var = (at0) af2Var.getCustom(11)) == null || (string = at0Var.getString(1)) == null) {
            string = "";
        }
        String str = string;
        p pVar = new p(this);
        q qVar = q.f366331d;
        iVar.getClass();
        new zo.h(al2Var, lastBuffer, gVar, id6, fFloatValue, fFloatValue2, 2, 4, i16, str).j().i(new ap.f(pVar, qVar, iVar, integer2));
        return true;
    }

    public final void clear() {
        at0 at0Var;
        String strB3 = B3();
        d0 d0Var = d0.f366182a;
        synchronized (d0.f366185d) {
            String str = s.class.getCanonicalName() + '_' + strB3;
            Map map = d0.f366183b;
            androidx.lifecycle.l1 l1Var = (androidx.lifecycle.l1) ((LinkedHashMap) map).get(str);
            if (l1Var != null) {
                l1Var.a();
            }
            map.remove(str);
            d0.f366184c.remove(str);
            com.tencent.mm.sdk.platformtools.m2.j(d0.f366186e, "clear combinedKey:" + str, null);
        }
        String str2 = this.f366362h;
        StringBuilder sb6 = new StringBuilder("clear columnid:");
        af2 af2Var = this.f366359e;
        sb6.append((af2Var == null || (at0Var = (at0) af2Var.getCustom(11)) == null) ? null : Integer.valueOf(at0Var.getInteger(0)));
        sb6.append(" sharedKey:");
        sb6.append(strB3);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        clear();
    }
}
