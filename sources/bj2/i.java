package bj2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.feed.gz;
import com.tencent.mm.plugin.finder.feed.ix;
import com.tencent.mm.plugin.finder.feed.or;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.t;
import j42.o;
import oh5.f0;
import wq4.af2;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class i implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f16498a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f16499b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16500c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f16501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f16502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f16504g;

    public i(k kVar, long j16, int i16, long j17, boolean z16, int i17, h hVar) {
        this.f16498a = kVar;
        this.f16499b = j16;
        this.f16500c = i16;
        this.f16501d = j17;
        this.f16502e = z16;
        this.f16503f = i17;
        this.f16504g = hVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        RecyclerView recyclerView;
        c2 adapter;
        or orVar;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        f0 f0Var = f0.f319900a;
        long j16 = this.f16499b;
        k kVar = this.f16498a;
        h hVar = this.f16504g;
        if ((i16 == 0 && fVar.f66521b == 0) || o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                FinderContact finderContact = new FinderContact();
                FinderContact contact = finderObject.getContact();
                finderContact.setUsername(contact != null ? contact.getUsername() : null);
                FinderContact contact2 = finderObject.getContact();
                finderContact.setNickname(contact2 != null ? contact2.getNickname() : null);
                FinderContact contact3 = finderObject.getContact();
                finderContact.setHeadUrl(contact3 != null ? contact3.getHeadUrl() : null);
                FinderContact contact4 = finderObject.getContact();
                finderContact.setAuthInfo(contact4 != null ? contact4.getAuthInfo() : null);
                FinderContact contact5 = finderObject.getContact();
                finderContact.setExtInfo(contact5 != null ? contact5.getExtInfo() : null);
                b32.g.m(b32.h.f11556a, finderContact, false, 2, null);
                FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
                this.f16498a.G3(this.f16499b, this.f16500c, this.f16501d, this.f16502e, this.f16503f);
                if (hVar != null) {
                    af2 place_holder_info = finderItemA.getFinderObject().getPlace_holder_info();
                    yx yxVar = ((ix) hVar).f101154a;
                    if (place_holder_info == null && (orVar = yxVar.f105318m) != null) {
                        ((gz) orVar).l(false);
                    }
                    if (yxVar.C.getDataList().size() != 0) {
                        return f0Var;
                    }
                    m2.j(yxVar.T, "preloadCallback data list size = 0 feedId=" + finderItemA.getId(), null);
                    yxVar.C.getDataList().add(t.f214868a.p(finderItemA));
                    or orVar2 = yxVar.f105318m;
                    if (orVar2 == null || (recyclerView = ((gz) orVar2).getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
                        return f0Var;
                    }
                    adapter.notifyDataSetChanged();
                    return f0Var;
                }
            } else {
                this.f16498a.G3(this.f16499b, this.f16500c, this.f16501d, this.f16502e, this.f16503f);
                kVar.getClass();
                cl2.k.f24702a.l(j16);
                if (hVar != null) {
                    return f0Var;
                }
            }
        } else {
            this.f16498a.G3(this.f16499b, this.f16500c, this.f16501d, this.f16502e, this.f16503f);
            kVar.getClass();
            cl2.k.f24702a.l(j16);
            if (hVar != null) {
                return f0Var;
            }
        }
        return null;
    }
}
