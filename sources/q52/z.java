package q52;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.video.FinderVideoViewForTopic;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import oe2.l4;
import oe2.n4;
import oe2.p4;
import sf2.d3;
import tw4.u7;
import wq4.q04;
import wq4.v72;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class z implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f333319a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f333320b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f333321c;

    public z(Context context, int i16, int i17) {
        this.f333319a = context;
        this.f333320b = i16;
        this.f333321c = i17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.List] */
    @Override // a65.a
    public Object call(Object obj) {
        String str;
        String str2;
        String str3;
        int i16;
        String str4;
        LinkedList<FinderMedia> media;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("FinderOpenRedPacketEditPageHelper", "getFinderObject result errType:" + fVar.f66520a + " errCode:" + fVar.f66521b, null);
        int i17 = fVar.f66520a;
        Context context = this.f333319a;
        if (i17 == 0 && fVar.f66521b == 0) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                b0 b0Var = b0.f333191a;
                Context context2 = this.f333319a;
                int i18 = this.f333320b;
                int i19 = this.f333321c;
                long id6 = finderObject.getId();
                int i26 = j42.i0.i(finderObject);
                if (4 != i26) {
                    m2.j("FinderOpenRedPacketEditPageHelper", "[downloadVideo] return due to not video, mediaType:" + i26 + " feedId:" + ah0.v.t(id6), null);
                    b0Var.b(context2, true);
                } else {
                    FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                    LinkedList linkedListH = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : cl2.z.h(media);
                    if (linkedListH == null || linkedListH.isEmpty()) {
                        m2.j("FinderOpenRedPacketEditPageHelper", "[downloadVideo] return due to has no video, feedId=".concat(ah0.v.t(id6)), null);
                        b0Var.b(context2, true);
                    } else {
                        q04 q04Var = (q04) ph5.n0.V(linkedListH);
                        StringBuilder sb6 = new StringBuilder("[downloadVideo] before filter, mediaSpecs size:");
                        sb6.append(q04Var.getList(15).size());
                        sb6.append(" list:");
                        LinkedList list = q04Var.getList(15);
                        String str5 = "getSpec(...)";
                        kotlin.jvm.internal.o.f(list, "getSpec(...)");
                        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                        Iterator it = list.iterator();
                        while (true) {
                            str = " bitRate:";
                            str2 = str5;
                            str3 = "[fileFormat:";
                            i16 = i19;
                            str4 = " codingFormat:";
                            if (!it.hasNext()) {
                                break;
                            }
                            v72 v72Var = (v72) it.next();
                            arrayList.add("[fileFormat:" + v72Var.getString(0) + " codingFormat:" + v72Var.getString(3) + " bitRate:" + v72Var.getInteger(2) + " ]");
                            str5 = str2;
                            it = it;
                            i19 = i16;
                            i18 = i18;
                        }
                        int i27 = i18;
                        sb6.append(arrayList);
                        sb6.append(" feedId:");
                        sb6.append(ah0.v.t(id6));
                        m2.j("FinderOpenRedPacketEditPageHelper", sb6.toString(), null);
                        String string = q04Var.getString(9);
                        String str6 = "";
                        if (string == null) {
                            string = "";
                        }
                        Iterator it5 = dl2.w.f214876a.d(string).iterator();
                        while (true) {
                            String str7 = " fileSize:";
                            String str8 = str6;
                            String str9 = " filePath:";
                            String str10 = str;
                            if (it5.hasNext()) {
                                d3 d3Var = (d3) it5.next();
                                Iterator it6 = it5;
                                String str11 = str4;
                                m2.j("FinderOpenRedPacketEditPageHelper", "[queryByOriginalMediaId] originMediaId:" + string + " fileFormat:" + d3Var.field_fileFormat, null);
                                if (d3Var.J0() && b0Var.a(d3Var.D0())) {
                                    m2.j("FinderOpenRedPacketEditPageHelper", "[downloadVideo] exist, originMediaId:" + string + " fileFormat:" + d3Var.field_fileFormat + " filePath:" + d3Var.D0() + " fileSize:" + up4.a.f(d3Var.D0()) + " feedId:" + ah0.v.t(id6), null);
                                    b0Var.c(context2, finderObject, d3Var.D0(), i27, i16);
                                    break;
                                }
                                str6 = str8;
                                str = str10;
                                it5 = it6;
                                str4 = str11;
                            } else {
                                String str12 = str4;
                                ArrayList arrayList2 = new ArrayList();
                                LinkedList list2 = q04Var.getList(15);
                                kotlin.jvm.internal.o.f(list2, str2);
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj2 : list2) {
                                    FinderObject finderObject2 = finderObject;
                                    Context context3 = context2;
                                    String str13 = str7;
                                    if (kotlin.jvm.internal.o.b(((v72) obj2).getString(3), "h265")) {
                                        arrayList3.add(obj2);
                                    }
                                    finderObject = finderObject2;
                                    context2 = context3;
                                    str7 = str13;
                                }
                                Context context4 = context2;
                                FinderObject finderObject3 = finderObject;
                                String str14 = str7;
                                boolean z16 = !arrayList3.isEmpty();
                                ArrayList arrayListC = arrayList3;
                                if (!z16) {
                                    ArrayList arrayList4 = new ArrayList();
                                    for (Object obj3 : list2) {
                                        if (kotlin.jvm.internal.o.b(((v72) obj3).getString(3), "h264")) {
                                            arrayList4.add(obj3);
                                        }
                                    }
                                    boolean z17 = !arrayList4.isEmpty();
                                    arrayListC = arrayList4;
                                    if (!z17) {
                                        v72 v72Var2 = new v72();
                                        f40 f40Var = f40.f119621e;
                                        v72Var2.set(0, "xV0");
                                        arrayListC = ph5.b0.c(v72Var2);
                                    }
                                }
                                arrayList2.addAll(arrayListC);
                                if (arrayList2.size() > 1) {
                                    ph5.g0.t(arrayList2, new y());
                                }
                                StringBuilder sb7 = new StringBuilder("[downloadVideo] after filter, mediaSpecs size:");
                                sb7.append(arrayList2.size());
                                sb7.append(" list:");
                                ArrayList arrayList5 = new ArrayList(ph5.d0.q(arrayList2, 10));
                                Iterator it7 = arrayList2.iterator();
                                while (it7.hasNext()) {
                                    v72 v72Var3 = (v72) it7.next();
                                    StringBuilder sb8 = new StringBuilder(str3);
                                    String str15 = str3;
                                    sb8.append(v72Var3.getString(0));
                                    String str16 = str12;
                                    sb8.append(str16);
                                    sb8.append(v72Var3.getString(3));
                                    sb8.append(str10);
                                    sb8.append(v72Var3.getInteger(2));
                                    sb8.append(']');
                                    arrayList5.add(sb8.toString());
                                    it7 = it7;
                                    str9 = str9;
                                    str12 = str16;
                                    str3 = str15;
                                }
                                String str17 = str12;
                                String str18 = str9;
                                sb7.append(arrayList5);
                                sb7.append(" feedId:");
                                sb7.append(ah0.v.t(id6));
                                m2.j("FinderOpenRedPacketEditPageHelper", sb7.toString(), null);
                                int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.A0).getValue()).p()).intValue();
                                x[] xVarArr = x.f333313d;
                                v72 v72Var4 = iIntValue == 2 ? (v72) ph5.n0.g0(arrayList2) : iIntValue == 1 ? (v72) arrayList2.get(arrayList2.size() / 2) : (v72) ph5.n0.V(arrayList2);
                                zi2.h hVar = zi2.l.X;
                                f40 f40VarC = hVar.c(v72Var4.getString(0));
                                String string2 = v72Var4.getString(0);
                                String string3 = v72Var4.getString(3);
                                if (string3 == null) {
                                    string3 = str8;
                                }
                                p4 p4Var = new p4(q04Var, f40VarC, string2, hVar.b(string3), 0, null, false, null, 240, null);
                                m2.j("FinderOpenRedPacketEditPageHelper", "[downloadVideo] mediaType:" + i26 + " fileFormat:" + v72Var4.getString(0) + str17 + v72Var4.getString(3) + "bitRate:" + v72Var4.getInteger(2) + "} filePath:" + p4Var.getPath() + " url:" + p4Var.getUrl() + " feedId:" + ah0.v.t(id6), null);
                                String path = p4Var.getPath();
                                if (b0Var.a(path)) {
                                    m2.j("FinderOpenRedPacketEditPageHelper", "[downloadVideo] target exist, originMediaId:" + string + str18 + p4Var.getPath() + str14 + up4.a.f(path) + " feedId:" + ah0.v.t(id6), null);
                                    b0Var.c(context4, finderObject3, p4Var.getPath(), i27, i16);
                                } else {
                                    w wVar = new w(context4, finderObject3, i27, i16);
                                    FinderItem finderItemA = FinderItem.Companion.a(finderObject3, 0);
                                    FinderVideoViewForTopic finderVideoViewForTopic = new FinderVideoViewForTopic(context4);
                                    b0.f333192b = finderVideoViewForTopic;
                                    finderVideoViewForTopic.o0(p4Var, false, FeedData.Companion.b(finderItemA));
                                    FinderVideoViewForTopic finderVideoViewForTopic2 = b0.f333192b;
                                    if (finderVideoViewForTopic2 != null) {
                                        finderVideoViewForTopic2.setScaleType(k1.COVER);
                                    }
                                    FinderVideoViewForTopic finderVideoViewForTopic3 = b0.f333192b;
                                    if (finderVideoViewForTopic3 != null) {
                                        finderVideoViewForTopic3.setIOnlineVideoProxy(new l4(new n4(0, null, 2, null), p4Var, wVar));
                                    }
                                    FinderVideoViewForTopic finderVideoViewForTopic4 = b0.f333192b;
                                    if (finderVideoViewForTopic4 != null) {
                                        finderVideoViewForTopic4.setIsShowBasicControls(false);
                                    }
                                    FinderVideoViewForTopic finderVideoViewForTopic5 = b0.f333192b;
                                    if (finderVideoViewForTopic5 != null) {
                                        finderVideoViewForTopic5.setLoop(true);
                                    }
                                    FinderVideoViewForTopic finderVideoViewForTopic6 = b0.f333192b;
                                    if (finderVideoViewForTopic6 != null) {
                                        finderVideoViewForTopic6.setMute(true);
                                    }
                                    FinderVideoViewForTopic finderVideoViewForTopic7 = b0.f333192b;
                                    if (finderVideoViewForTopic7 != null) {
                                        finderVideoViewForTopic7.p0();
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                m2.j("FinderOpenRedPacketEditPageHelper", "[onFailed]", null);
                FinderVideoViewForTopic finderVideoViewForTopic8 = b0.f333192b;
                if (finderVideoViewForTopic8 != null) {
                    finderVideoViewForTopic8.stop();
                }
                b0.f333192b = null;
                r3 r3Var = b0.f333193c;
                if (r3Var != null) {
                    r3Var.dismiss();
                }
                b0.f333193c = null;
                u7.makeText(context, R.string.eqz, 0).show();
            }
        } else {
            m2.j("FinderOpenRedPacketEditPageHelper", "[onFailed]", null);
            FinderVideoViewForTopic finderVideoViewForTopic9 = b0.f333192b;
            if (finderVideoViewForTopic9 != null) {
                finderVideoViewForTopic9.stop();
            }
            b0.f333192b = null;
            r3 r3Var2 = b0.f333193c;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            b0.f333193c = null;
            u7.makeText(context, R.string.eqz, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
