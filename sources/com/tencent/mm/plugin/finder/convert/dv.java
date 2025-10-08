package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;

/* loaded from: classes2.dex */
public final class dv extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final al2 f97665e;

    /* renamed from: f, reason: collision with root package name */
    public final int f97666f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f97667g = oh5.h.a(cv.f97575d);

    public dv(al2 al2Var, int i16) {
        this.f97665e = al2Var;
        this.f97666f = i16;
    }

    public static final void n(dv dvVar, MMActivity mMActivity, FinderObject finderObject, com.tencent.mm.plugin.finder.feed.kr krVar, int i16, int i17) {
        int i18;
        int i19;
        dvVar.getClass();
        LinkedList list = krVar.f101352d.getList(4);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        StringBuilder sb6 = new StringBuilder("[jump2HotTab] finderObject=");
        sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        sb6.append(" objectList=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((FinderObject) it.next()).getId()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamCardFeedConvert", sb6.toString(), null);
        LinkedList linkedList = krVar.f101354f;
        if (linkedList == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.StreamCardFeedConvert", "rvFeedList is empty", null);
            return;
        }
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.c(mMActivity).a(FinderHomeUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        FinderHomeUIC finderHomeUIC = (FinderHomeUIC) c1VarA;
        to2.g0 g0VarA3 = ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(4);
        g0VarA3.a(to2.i0.f366254g);
        g0VarA3.f366225h = System.currentTimeMillis();
        g0VarA3.f366220c = Collections.synchronizedList(new ArrayList(krVar.f101354f));
        Bundle bundle = new Bundle();
        to2.s1 s1Var = (to2.s1) ((oh5.n) dvVar.f97667g).getValue();
        LinkedList list2 = krVar.f101352d.getList(4);
        kotlin.jvm.internal.o.f(list2, "getObject(...)");
        String token = to2.s1.f366372i.a(krVar);
        vu vuVar = new vu(bundle);
        s1Var.getClass();
        kotlin.jvm.internal.o.g(token, "token");
        ConcurrentHashMap concurrentHashMap = s1Var.f366373e;
        if (concurrentHashMap.containsKey(token)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamCardVM", "[checkPreloadForReportReadStats] token=" + token + " has exist.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.StreamCardVM", "[checkPreloadForReportReadStats] token=" + token + " not exist.", null);
            concurrentHashMap.put(token, list2);
            vuVar.invoke();
        }
        bundle.putInt("RequestScene", 1);
        if (finderObject != null) {
            Iterator it5 = list.iterator();
            i18 = 0;
            while (it5.hasNext()) {
                if (((FinderObject) it5.next()).getId() == finderObject.getId()) {
                    break;
                } else {
                    i18++;
                }
            }
            i18 = -1;
        } else {
            i18 = -1;
        }
        bundle.putInt("ScrollPosition", i18);
        if (i16 == 1) {
            i19 = 4;
            bundle.putInt("Source", 3);
        } else if (i16 != 3) {
            i19 = 4;
            if (i16 != 4) {
                bundle.putInt("Source", 4);
            } else {
                bundle.putInt("Source", 2);
            }
        } else {
            i19 = 4;
            bundle.putInt("Source", 2);
        }
        List listSubList = krVar.f101352d.getList(i19).subList(0, Math.min(3, krVar.f101352d.getList(i19).size()));
        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
        Iterator it6 = listSubList.iterator();
        String totalFeedId = "";
        while (it6.hasNext()) {
            totalFeedId = totalFeedId + ah0.v.t(((FinderObject) it6.next()).getId()) + '|';
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        String strT = ah0.v.t(finderObject != null ? finderObject.getId() : 0L);
        al2 al2VarK3 = ((jz) d05.z.f207384a.a(mMActivity).a(jz.class)).K3(dvVar.f97666f);
        f3Var.getClass();
        kotlin.jvm.internal.o.g(totalFeedId, "totalFeedId");
        ql3.f.INSTANCE.c(20586, Integer.valueOf(i16), strT, Integer.valueOf(i18 + 1), Long.valueOf(nt0.kc.c()), totalFeedId, Integer.valueOf(i17), Integer.valueOf(al2VarK3.getInteger(5)), al2VarK3.getString(2), al2VarK3.getString(0));
        finderHomeUIC.Q3(4, bundle);
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43954v;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.plugin.finder.feed.kr item = (com.tencent.mm.plugin.finder.feed.kr) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        y32.t tVarA = y32.t.a(holder.itemView);
        holder.itemView.setOnClickListener(new wu(this, item, i16));
        y32.m mVar = tVarA.f429327b;
        mVar.f429254a.setOnClickListener(new xu(this, tVarA, item, i16));
        y32.m mVar2 = tVarA.f429328c;
        mVar2.f429254a.setOnClickListener(new yu(this, tVarA, item, i16));
        y32.m mVar3 = tVarA.f429329d;
        mVar3.f429254a.setOnClickListener(new zu(this, tVarA, item, i16));
        tVarA.f429331f.setOnClickListener(new av(this, item, i16));
        to2.s1 s1Var = (to2.s1) ((oh5.n) this.f97667g).getValue();
        s1Var.getClass();
        s1Var.f366374f.put(to2.s1.f366372i.a(item), Integer.valueOf(i16));
        tVarA.f429332g.setText(item.f101352d.getString(1));
        tVarA.f429330e.setText(item.f101352d.getString(2));
        LinkedList list2 = item.f101352d.getList(4);
        kotlin.jvm.internal.o.f(list2, "getObject(...)");
        int i18 = 0;
        for (Object obj : list2) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            FinderObject finderObject = (FinderObject) obj;
            if (i18 == 0) {
                kotlin.jvm.internal.o.d(finderObject);
                o(mVar, finderObject);
            } else if (i18 == 1) {
                kotlin.jvm.internal.o.d(finderObject);
                o(mVar2, finderObject);
            } else if (i18 == 2) {
                kotlin.jvm.internal.o.d(finderObject);
                o(mVar3, finderObject);
            }
            i18 = i19;
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        y32.t tVarA = y32.t.a(holder.itemView);
        com.tencent.mm.ui.oj.o0(tVarA.f429332g.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(tVarA.f429330e.getPaint(), 0.8f);
        y32.m mVar = tVarA.f429327b;
        com.tencent.mm.ui.oj.o0(mVar.f429259f.getPaint(), 0.8f);
        y32.m mVar2 = tVarA.f429328c;
        com.tencent.mm.ui.oj.o0(mVar2.f429259f.getPaint(), 0.8f);
        y32.m mVar3 = tVarA.f429329d;
        com.tencent.mm.ui.oj.o0(mVar3.f429259f.getPaint(), 0.8f);
        WeImageView weImageView = mVar.f429258e;
        Context context = holder.f20431e;
        weImageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icon_filled_awesome, context.getResources().getColor(R.color.f35393an)));
        mVar2.f429258e.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icon_filled_awesome, context.getResources().getColor(R.color.f35393an)));
        mVar3.f429258e.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icon_filled_awesome, context.getResources().getColor(R.color.f35393an)));
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        s65.a1.h(itemView, new bv(holder, this));
    }

    public final void o(y32.m mVar, FinderObject finderObject) {
        LinkedList<FinderMedia> media;
        mVar.f429254a.setTag(finderObject);
        mVar.f429257d.setText(finderObject.getLikeCount() > 0 ? com.tencent.mm.plugin.finder.assist.w2.g(2, finderObject.getLikeCount()) : "0");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = mVar.f429254a.getContext();
        FinderContact contact = finderObject.getContact();
        FinderMedia finderMedia = null;
        String nickname = contact != null ? contact.getNickname() : null;
        ((w90.e) xVar).getClass();
        mVar.f429259f.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, nickname));
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        FinderContact contact2 = finderObject.getContact();
        oe2.w wVar = new oe2.w(contact2 != null ? contact2.getHeadUrl() : null, null, 2, null);
        ImageView avatar = mVar.f429255b;
        kotlin.jvm.internal.o.f(avatar, "avatar");
        dVarA.c(wVar, avatar, p1Var.h(oe2.o1.f319029h));
        fj0.d dVarE = p1Var.e();
        dl2.s sVar = dl2.t.f214868a;
        FinderObjectDesc objectDesc = finderObject.getObjectDesc();
        if (objectDesc != null && (media = objectDesc.getMedia()) != null) {
            finderMedia = media.getFirst();
        }
        if (finderMedia == null) {
            finderMedia = new FinderMedia();
        }
        gj0.c cVarA = dVarE.a(new oe2.l1(cl2.z.i(finderMedia), f40.f119622f, null, null, 12, null));
        cVarA.h(p1Var.h(oe2.o1.f319025d));
        ImageView cover = mVar.f429256c;
        kotlin.jvm.internal.o.f(cover, "cover");
        cVarA.c(cover);
    }
}
