package my2;

import android.util.Base64;
import com.tencent.ilink.NetworkManager;
import com.tencent.ilink.network.IlinkBypassMsgItem;
import com.tencent.ilink.network.IlinkBypassMsgList;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import ny2.h0;
import ph5.b1;
import wq4.ad6;
import wq4.id6;
import wq4.td6;
import wq4.xg0;
import wq4.zc6;

/* loaded from: classes8.dex */
public final class u implements NetworkManager.ReceiveAppMessageEvent {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f307764a;

    public u(v vVar) {
        this.f307764a = vVar;
    }

    @Override // com.tencent.ilink.NetworkManager.ReceiveAppMessageEvent
    public final void event(IlinkBypassMsgList ilinkBypassMsgList) {
        LinkedList<IlinkBypassMsgItem> msgitems;
        m2.j("MicroMsg.ILinkFeatureService", "onReceiveAppMessageEvent!", null);
        if (ilinkBypassMsgList == null || (msgitems = ilinkBypassMsgList.getMsgitems()) == null) {
            return;
        }
        Iterator<T> it = msgitems.iterator();
        while (it.hasNext()) {
            ny2.s sVar = (ny2.s) ny2.s.f315468i.parseFrom(((IlinkBypassMsgItem) it.next()).getContent().g());
            byte[] bArrDecode = Base64.decode(sVar.getContent(), 2);
            m2.j("MicroMsg.ILinkFeatureService", "onReceiveAppMessageEvent cmd:" + sVar.g(), null);
            boolean zEquals = sVar.g().equals("ILINK_SDK_LITEAPP_RESOURCE_UPDATE");
            v vVar = this.f307764a;
            if (zEquals) {
                ny2.y yVar = (ny2.y) ny2.y.f315488i.parseFrom(bArrDecode);
                ArrayList arrayList = new ArrayList();
                List<h0> list = yVar.f315491f;
                if (list != null) {
                    for (h0 h0Var : list) {
                        String strG = h0Var.g();
                        kotlin.jvm.internal.o.f(strG, "getResourceName(...)");
                        arrayList.add(new y20.p(strG, h0Var.f315383f));
                    }
                }
                Iterator it5 = vVar.f307773o.entrySet().iterator();
                while (it5.hasNext()) {
                    y20.q qVar = (y20.q) ((Map.Entry) it5.next()).getValue();
                    String strI = yVar.i();
                    kotlin.jvm.internal.o.f(strI, "getProjectId(...)");
                    qVar.c(strI, arrayList);
                }
            } else if (sVar.g().equals("ILINK_SDK_RESOURCE_BUGFIX_CDN")) {
                zc6 zc6Var = new zc6();
                zc6Var.parseFrom(bArrDecode);
                oy2.b bVar = new oy2.b();
                bVar.field_resourceRet = 0;
                bVar.field_projectId = zc6Var.f415928d;
                bVar.field_resourceName = zc6Var.f415929e;
                bVar.field_resourceVersion = zc6Var.f415931g;
                bVar.field_resourceSize = zc6Var.f415932h;
                bVar.field_url = zc6Var.f415934m;
                bVar.field_md5 = zc6Var.f415933i;
                bVar.field_createTime = System.currentTimeMillis();
                bVar.field_resourceStoreType = zc6Var.f415940s;
                xg0 xg0Var = zc6Var.f415942u;
                if (xg0Var != null) {
                    bVar.field_encryptAlgo = xg0Var.f414297d;
                    bVar.field_encryptFileSize = xg0Var.f414298e;
                    String str = xg0Var.f414299f;
                    if (str == null) {
                        str = "";
                    }
                    bVar.field_encryptMd5 = str;
                    String str2 = xg0Var.f414300g;
                    if (str2 == null) {
                        str2 = "";
                    }
                    bVar.field_encryptUrl = str2;
                    com.tencent.mm.protobuf.g gVar = xg0Var.f414301h;
                    bVar.field_encryptKey = gVar != null ? gVar.g() : null;
                    com.tencent.mm.protobuf.g gVar2 = xg0Var.f414302i;
                    bVar.field_encryptIv = gVar2 != null ? gVar2.g() : null;
                    com.tencent.mm.protobuf.g gVar3 = xg0Var.f414303m;
                    bVar.field_encryptTag = gVar3 != null ? gVar3.g() : null;
                    com.tencent.mm.protobuf.g gVar4 = xg0Var.f414304n;
                    bVar.field_encryptAad = gVar4 != null ? gVar4.g() : null;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = zc6Var.f415939r.f395473d.size();
                for (int i16 = 0; i16 < size; i16++) {
                    arrayList2.add(b1.d(new oh5.l(((td6) zc6Var.f415939r.f395473d.get(i16)).f410695d, ((td6) zc6Var.f415939r.f395473d.get(i16)).f410696e)));
                }
                bVar.f1(arrayList2);
                bVar.field_baseVersion = zc6Var.f415930f;
                bVar.field_diffAlgo = zc6Var.f415935n;
                bVar.field_diffSize = zc6Var.f415936o;
                String str3 = zc6Var.f415937p;
                if (str3 == null) {
                    str3 = "";
                }
                bVar.field_diffMd5 = str3;
                String str4 = zc6Var.f415938q;
                if (str4 == null) {
                    str4 = "";
                }
                bVar.field_diffUrl = str4;
                xg0 xg0Var2 = zc6Var.f415941t;
                if (xg0Var2 != null) {
                    bVar.field_diffEncryptAlgo = xg0Var2.f414297d;
                    bVar.field_diffEncryptFileSize = xg0Var2.f414298e;
                    String str5 = xg0Var2.f414299f;
                    if (str5 == null) {
                        str5 = "";
                    }
                    bVar.field_diffEncryptMd5 = str5;
                    String str6 = xg0Var2.f414300g;
                    bVar.field_diffEncryptUrl = str6 != null ? str6 : "";
                    com.tencent.mm.protobuf.g gVar5 = xg0Var2.f414301h;
                    bVar.field_diffEncryptKey = gVar5 != null ? gVar5.g() : null;
                    com.tencent.mm.protobuf.g gVar6 = xg0Var2.f414302i;
                    bVar.field_diffEncryptIv = gVar6 != null ? gVar6.g() : null;
                    com.tencent.mm.protobuf.g gVar7 = xg0Var2.f414303m;
                    bVar.field_diffEncryptTag = gVar7 != null ? gVar7.g() : null;
                    com.tencent.mm.protobuf.g gVar8 = xg0Var2.f414304n;
                    bVar.field_diffEncryptAad = gVar8 != null ? gVar8.g() : null;
                }
                Iterator it6 = vVar.f307773o.entrySet().iterator();
                while (it6.hasNext()) {
                    ((y20.q) ((Map.Entry) it6.next()).getValue()).a(bVar);
                }
            } else if (!sVar.g().equals("ILINK_SDK_RESOURCE_RULE_MATCH_CDN")) {
                if (sVar.g().equals("ILINK_SDK_RESOURCE_CHECK_UPDATE_BACKEND")) {
                    ad6 ad6Var = new ad6();
                    ad6Var.parseFrom(bArrDecode);
                    Iterator it7 = vVar.f307773o.entrySet().iterator();
                    while (it7.hasNext()) {
                        y20.q qVar2 = (y20.q) ((Map.Entry) it7.next()).getValue();
                        String project_id = ad6Var.f394681d;
                        kotlin.jvm.internal.o.f(project_id, "project_id");
                        LinkedList resource_name = ad6Var.f394682e;
                        kotlin.jvm.internal.o.f(resource_name, "resource_name");
                        qVar2.b(project_id, resource_name);
                    }
                } else if (sVar.g().equals("ILINK_SDK_RESOURCE_GET_SPECIFIED_VERSION")) {
                    id6 id6Var = new id6();
                    id6Var.parseFrom(bArrDecode);
                    Iterator it8 = vVar.f307773o.entrySet().iterator();
                    while (it8.hasNext()) {
                        y20.q qVar3 = (y20.q) ((Map.Entry) it8.next()).getValue();
                        String project_id2 = id6Var.f401499d;
                        kotlin.jvm.internal.o.f(project_id2, "project_id");
                        String resource_name2 = id6Var.f401500e;
                        kotlin.jvm.internal.o.f(resource_name2, "resource_name");
                        qVar3.d(project_id2, resource_name2, id6Var.f401501f, id6Var.f401502g);
                    }
                }
            }
        }
    }
}
