package ja2;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.d21;
import wq4.iz3;
import wq4.th1;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f278813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f278814e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d21 f278815f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h0 f278816g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f278817h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(int i16, int i17, d21 d21Var, h0 h0Var, String str) {
        super(0);
        this.f278813d = i16;
        this.f278814e = i17;
        this.f278815f = d21Var;
        this.f278816g = h0Var;
        this.f278817h = str;
    }

    @Override // di5.a
    public Object invoke() {
        xd2.p pVar;
        int i16 = this.f278814e;
        h0 h0Var = this.f278816g;
        int i17 = this.f278813d;
        if (i17 == 0 && i16 == 0) {
            StringBuilder sb6 = new StringBuilder("loadRecommInfo() success - got ");
            d21 d21Var = this.f278815f;
            sb6.append(d21Var.getList(4).size() + d21Var.getList(1).size());
            sb6.append(" items, continueFlag=");
            sb6.append(d21Var.getInteger(3));
            m2.j("FinderLiveMicAnchorWidget", sb6.toString(), null);
            h0Var.f278852t = 0;
            h0Var.f278854v = d21Var.getInteger(3) == 1;
            com.tencent.mm.protobuf.g byteString = d21Var.getByteString(2);
            h0Var.f278851s = byteString != null ? byteString.g() : null;
            h0Var.f278853u = false;
            if (!h0Var.f278854v) {
                h0Var.f278855w = false;
            }
            LinkedList list = d21Var.getList(4);
            kotlin.jvm.internal.o.f(list, "getObjects(...)");
            boolean z16 = !list.isEmpty();
            ArrayList arrayList = h0Var.f278845m;
            if (z16) {
                m2.j("FinderLiveMicAnchorWidget", "Processing " + d21Var.getList(4).size() + " objects from response", null);
                LinkedList<FinderObject> list2 = d21Var.getList(4);
                kotlin.jvm.internal.o.f(list2, "getObjects(...)");
                for (FinderObject finderObject : list2) {
                    kotlin.jvm.internal.o.d(finderObject);
                    th1 th1Var = new th1();
                    FinderContact contact = finderObject.getContact();
                    if (contact == null) {
                        pVar = null;
                    } else {
                        th1Var.set(0, contact);
                        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
                        String headUrl = finderContact != null ? finderContact.getHeadUrl() : null;
                        FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
                        String username = finderContact2 != null ? finderContact2.getUsername() : null;
                        FinderContact finderContact3 = (FinderContact) th1Var.getCustom(0);
                        String nickname = finderContact3 != null ? finderContact3.getNickname() : null;
                        FinderContact finderContact4 = (FinderContact) th1Var.getCustom(0);
                        FinderAuthInfo authInfo = finderContact4 != null ? finderContact4.getAuthInfo() : null;
                        FinderContact finderContact5 = (FinderContact) th1Var.getCustom(0);
                        pVar = new xd2.p("", headUrl, username, nickname, 2, "", null, true, 0, authInfo, finderContact5 != null ? finderContact5.getSignature() : null, 0, 0, false, th1Var.getString(8), false, 0L, th1Var, false, null, (iz3) th1Var.getCustom(16), 0, 0, null, null, 0L, null, 0, 0L, FinderItem.Companion.a(finderObject, 0), null, 1609414656, null);
                    }
                    if (pVar != null) {
                        arrayList.add(pVar);
                    }
                }
            } else {
                kotlin.jvm.internal.o.f(d21Var.getList(1), "getContacts(...)");
                if (!r1.isEmpty()) {
                    m2.s("FinderLiveMicAnchorWidget", "Processing " + d21Var.getList(1).size() + " contacts from response", null);
                    LinkedList<th1> list3 = d21Var.getList(1);
                    kotlin.jvm.internal.o.f(list3, "getContacts(...)");
                    for (th1 th1Var2 : list3) {
                        kotlin.jvm.internal.o.d(th1Var2);
                        FinderContact finderContact6 = (FinderContact) th1Var2.getCustom(0);
                        String headUrl2 = finderContact6 != null ? finderContact6.getHeadUrl() : null;
                        FinderContact finderContact7 = (FinderContact) th1Var2.getCustom(0);
                        String username2 = finderContact7 != null ? finderContact7.getUsername() : null;
                        FinderContact finderContact8 = (FinderContact) th1Var2.getCustom(0);
                        String nickname2 = finderContact8 != null ? finderContact8.getNickname() : null;
                        FinderContact finderContact9 = (FinderContact) th1Var2.getCustom(0);
                        FinderAuthInfo authInfo2 = finderContact9 != null ? finderContact9.getAuthInfo() : null;
                        FinderContact finderContact10 = (FinderContact) th1Var2.getCustom(0);
                        arrayList.add(new xd2.p("", headUrl2, username2, nickname2, 2, "", null, true, 0, authInfo2, finderContact10 != null ? finderContact10.getSignature() : null, 0, 0, false, th1Var2.getString(8), false, 0L, th1Var2, false, null, (iz3) th1Var2.getCustom(16), 0, 0, null, null, 0L, null, 0, 0L, null, null, 2146285568, null));
                    }
                } else {
                    m2.s("FinderLiveMicAnchorWidget", "objects and contacts both empty ", null);
                }
            }
            h0Var.l();
        } else {
            m2.s("FinderLiveMicAnchorWidget", "loadRecommInfo() failed - errType=" + i17 + ", errCode=" + i16 + ", errMsg=" + this.f278817h + ", retry=" + h0Var.f278852t, null);
            h0Var.f278853u = false;
            int i18 = h0Var.f278852t + 1;
            h0Var.f278852t = i18;
            if (i18 > 3) {
                h0Var.f278854v = false;
                h0Var.f278855w = false;
                h0Var.l();
            } else {
                new Handler(Looper.getMainLooper()).postDelayed(new z(h0Var), h0Var.f278852t * 1000);
            }
        }
        return oh5.f0.f319900a;
    }
}
