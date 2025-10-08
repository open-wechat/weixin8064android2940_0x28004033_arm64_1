package dq;

import com.tencent.mm.autogen.mmdata.rpt.EmoticonRepairInfoStruct;
import com.tencent.mm.feature.emoji.api.m6;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.h4;
import com.tencent.mm.storage.r4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.r53;
import wq4.ur4;
import wq4.xf0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class d1 extends a {

    /* renamed from: g, reason: collision with root package name */
    public static final LinkedList f215321g = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final List f215322d;

    /* renamed from: e, reason: collision with root package name */
    public final int f215323e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f215324f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(t groupInfo, boolean z16) {
        boolean zContains;
        super(groupInfo);
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        if (!c()) {
            this.f215322d = new ArrayList();
            this.f215308c.add(new f0(groupInfo.f215395b));
            return;
        }
        if (z16) {
            this.f215322d = new ArrayList();
        } else {
            ArrayList arrayListF = bq.t.g().f(groupInfo.f215395b.field_productID);
            this.f215322d = arrayListF;
            m2.j("MicroMsg.PanelItemGroup", "StoreItemGroup: " + groupInfo.c() + " count: " + arrayListF.size() + '[' + groupInfo.f215395b.field_count + ']', null);
            int size = arrayListF.size();
            int i16 = groupInfo.f215395b.field_count;
            if (size != i16 && i16 > 0) {
                String strC = groupInfo.c();
                int i17 = groupInfo.f215395b.field_count;
                LinkedList linkedList = f215321g;
                synchronized (linkedList) {
                    zContains = linkedList.contains(strC);
                }
                if (!zContains) {
                    EmoticonRepairInfoStruct emoticonRepairInfoStruct = new EmoticonRepairInfoStruct();
                    emoticonRepairInfoStruct.f53301f = i17;
                    emoticonRepairInfoStruct.f53302g = arrayListF.size();
                    emoticonRepairInfoStruct.f53299d = emoticonRepairInfoStruct.b("ProductId", strC, true);
                    synchronized (linkedList) {
                        linkedList.add(strC);
                    }
                    r53 r53Var = new r53();
                    uu4.s sVarX0 = r4.f().d().x0(strC);
                    if ((sVarX0 != null ? sVarX0.field_content : null) != null) {
                        try {
                            r53Var.parseFrom(sVarX0.field_content);
                            xf0 xf0Var = r53Var.f408766d;
                            if ((xf0Var != null ? xf0Var.f414270y : null) != null && xf0Var.f414270y.size() == i17) {
                                LinkedList<ur4> ThumbExtList = r53Var.f408766d.f414270y;
                                kotlin.jvm.internal.o.f(ThumbExtList, "ThumbExtList");
                                ArrayList arrayList = new ArrayList(ph5.d0.q(ThumbExtList, 10));
                                for (ur4 ur4Var : ThumbExtList) {
                                    kotlin.jvm.internal.o.d(ur4Var);
                                    EmojiInfo emojiInfoX1 = r4.f().c().X1(ur4Var.f411903f);
                                    if (emojiInfoX1 == null) {
                                        m2.s("MicroMsg.PanelItemGroup", "repair emoji create " + ur4Var.f411903f, null);
                                        emojiInfoX1 = new EmojiInfo();
                                        emojiInfoX1.field_md5 = ur4Var.f411903f;
                                        emojiInfoX1.field_thumbUrl = ur4Var.f411906i;
                                        emojiInfoX1.field_cdnUrl = ur4Var.f411905h;
                                        emojiInfoX1.field_aeskey = ur4Var.f411904g;
                                        emojiInfoX1.field_encrypturl = ur4Var.f411907m;
                                        emojiInfoX1.field_externUrl = ur4Var.f411908n;
                                        emojiInfoX1.field_externMd5 = ur4Var.f411909o;
                                        emojiInfoX1.field_activityid = ur4Var.f411910p;
                                        emojiInfoX1.field_groupId = strC;
                                    } else if (!kotlin.jvm.internal.o.b(emojiInfoX1.field_groupId, strC)) {
                                        m2.s("MicroMsg.PanelItemGroup", "repair emoji " + emojiInfoX1.getMd5() + " from [" + emojiInfoX1.field_groupId + "] to [" + strC + ']', null);
                                        emojiInfoX1.field_groupId = strC;
                                    }
                                    arrayList.add(emojiInfoX1);
                                }
                                z = arrayListF.size() != arrayList.size();
                                r4.f().c().W2(arrayList, strC);
                            }
                            if (z) {
                                bq.t.g().f17347j.remove(strC);
                                ArrayList arrayListF2 = bq.t.g().f(strC);
                                if (!arrayListF2.isEmpty()) {
                                    this.f215322d.clear();
                                    this.f215322d.addAll(arrayListF2);
                                    m2.j("MicroMsg.PanelItemGroup", "StoreItemGroup: " + this.f215306a.c() + " repair count: " + this.f215322d.size(), null);
                                }
                            }
                            emoticonRepairInfoStruct.f53303h = this.f215322d.size();
                            emoticonRepairInfoStruct.k();
                        } catch (IOException e16) {
                            m2.e("MicroMsg.PanelItemGroup", "exception:%s", c4.c(e16));
                        }
                    } else {
                        emoticonRepairInfoStruct.f53300e = 1;
                        emoticonRepairInfoStruct.k();
                    }
                }
            }
            zv4 zv4VarC = bq.t.g().c(groupInfo.f215395b.field_productID);
            if (zv4VarC != null) {
                i0 i0Var = this.f215307b;
                i0Var.f215362c = zv4VarC;
                if (((m6) bv4.n0.c(m6.class)) != null) {
                    cu1.p.f206136a.b(zv4VarC.f416409d, new h0(i0Var));
                }
                this.f215307b.f215363d = h4.f183430a.a(zv4VarC.f416409d).a();
                this.f215324f = this.f215307b.f215363d;
            }
            this.f215308c.add(this.f215307b);
        }
        this.f215323e = this.f215322d.size();
        Iterator it = this.f215322d.iterator();
        while (it.hasNext()) {
            this.f215308c.add(new g((EmojiInfo) it.next(), 2, null, 0, 12, null));
        }
    }

    @Override // dq.k0
    public int a() {
        return this.f215323e;
    }

    public final boolean c() {
        r rVar = this.f215306a;
        kotlin.jvm.internal.o.e(rVar, "null cannot be cast to non-null type com.tencent.mm.emoji.model.panel.EmojiPanelGroupItemGroup");
        return ((t) rVar).f215395b.field_sync == 2 || x8.D0(((t) rVar).f215395b.field_productID, "17");
    }
}
