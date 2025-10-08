package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.q04;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class ck implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zk f100621a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.p f100622b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f100623c;

    public ck(zk zkVar, di5.p pVar, di5.l lVar) {
        this.f100621a = zkVar;
        this.f100622b = pVar;
        this.f100623c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException, Resources.NotFoundException {
        oh5.f0 f0Var;
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        q04 q04Var;
        FinderItem feedObject2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        zk zkVar = this.f100621a;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "get feed detail success", null);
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
                sf2.r1 r1Var = (sf2.r1) dl2.t.f214868a.p(finderItemA);
                di5.l lVar = this.f100623c;
                if (lVar != null) {
                    lVar.invoke(finderObject);
                }
                zkVar.f105450v = finderObject.getId();
                MMActivity activity = zkVar.f105435d;
                kotlin.jvm.internal.o.g(activity, "activity");
                ((com.tencent.mm.plugin.finder.viewmodel.component.gu) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.gu.class)).C3("first_feedid", ah0.v.t(zkVar.f105450v));
                String objectNonceId = finderObject.getObjectNonceId();
                if (objectNonceId == null) {
                    objectNonceId = "";
                }
                zkVar.f105452x = objectNonceId;
                cl2.k.f24702a.n(finderItemA, cl2.j.f24700l);
                sf2.r1 r1Var2 = zkVar.f105453y;
                if (r1Var2 != null) {
                    r1Var2.getFeedObject().setCommentCount(r1Var.getFeedObject().getCommentCount());
                    r1Var2.getFeedObject().setLikeCount(r1Var.getFeedObject().getLikeCount());
                    r1Var2.getFeedObject().setForwardCount(r1Var.getFeedObject().getForwardCount());
                    FinderContact contact6 = r1Var.getFeedObject().getFeedObject().getContact();
                    if (contact6 != null) {
                        r1Var2.getFeedObject().getFeedObject().setContact(contact6);
                        r1Var2.P0(b32.d.h(contact6, null, false, 3, null));
                    }
                    zk.b(zkVar, r1Var2, new oh5.l(12, null), 0, 4, null);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "cache exit,refresh apart", null);
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    zk.b(zkVar, r1Var, null, 0, 6, null);
                    zkVar.e().getDataListJustForAdapter().clear();
                }
                StringBuilder sb6 = new StringBuilder("[loadFirstFeed] feed=");
                sf2.r1 r1Var3 = zkVar.f105453y;
                sb6.append((r1Var3 == null || (feedObject2 = r1Var3.getFeedObject()) == null) ? null : Long.valueOf(feedObject2.getId()));
                sb6.append(" => ");
                sf2.r1 r1Var4 = zkVar.f105453y;
                sb6.append((r1Var4 == null || (feedObject = r1Var4.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) ? null : q04Var.getString(0));
                sb6.append(" updateFeed=");
                sb6.append(r1Var.getFeedObject().getId());
                sb6.append(" => ");
                q04 q04Var2 = (q04) ph5.n0.X(r1Var.getFeedObject().getMediaList());
                sb6.append(q04Var2 != null ? q04Var2.getString(0) : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", sb6.toString(), null);
                ah0.v.V(new bk(zkVar));
                return f0Var2;
            }
        } else {
            int i17 = fVar.f66521b;
            di5.p pVar = this.f100622b;
            if (i17 == -4011 || i17 == -4033 || i17 == -4036 || i17 == -5002) {
                cl2.k.f24702a.l(zkVar.f105450v);
                if (pVar != null) {
                    pVar.invoke(Integer.valueOf(fVar.f66521b), fVar.f66522c);
                    return f0Var2;
                }
            } else if (pVar != null) {
                pVar.invoke(Integer.valueOf(i17), fVar.f66522c);
                return f0Var2;
            }
        }
        return null;
    }
}
