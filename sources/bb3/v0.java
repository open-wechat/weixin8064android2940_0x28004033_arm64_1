package bb3;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostPagePreviewStruct;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.storage.h30;
import com.tencent.mm.plugin.mv.ui.MusicMvPostUI;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import f12.t2;
import fk2.k2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nt0.kc;
import wq4.g04;
import wq4.k14;
import wq4.lh4;
import wq4.oh2;
import wq4.q04;
import wq4.v04;

/* loaded from: classes2.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvPostUI f14063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(MusicMvPostUI musicMvPostUI) {
        super(1);
        this.f14063d = musicMvPostUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16;
        lh4 lh4Var;
        String str;
        MusicMvPostUI musicMvPostUI;
        long jD1;
        FinderObject finderObject;
        FinderContact finderContact;
        im2.e0 e0Var;
        String str2;
        String str3;
        String str4;
        FinderObject finderObject2;
        int i16;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        LinkedList<FinderMedia> media2;
        FinderMedia first;
        e30 e30VarO0;
        lh4 it = (lh4) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.getLong(4) == 0 || (e30VarO0 = ((w6) bv4.n0.c(w6.class)).Wc().O0(it.getLong(4))) == null) {
            j16 = 0;
        } else if (e30VarO0.field_objectId != 0) {
            ((w6) bv4.n0.c(w6.class)).Wc().d1(it.getLong(4));
            j16 = e30VarO0.field_objectId;
            m2.j("MicroMsg.Mv.MusicMvPostUI", "post svr draft", null);
        } else {
            h30.f119748a.a(it.getLong(4));
            j16 = 0;
        }
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0 e0Var2 = im2.e0.f270956a;
        MusicMvPostUI musicMvPostUI2 = this.f14063d;
        AppCompatActivity context = musicMvPostUI2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String userName = np2.c.e(context);
        kotlin.jvm.internal.o.g(userName, "userName");
        FinderObject finderObject3 = (FinderObject) it.getCustom(0);
        LinkedList<FinderObject> list = it.getList(1);
        String string = it.getString(2);
        FinderObjectDesc objectDesc2 = finderObject3 != null ? finderObject3.getObjectDesc() : null;
        s1 s1VarB = b32.h.f11556a.b(userName);
        oh2 oh2Var = new oh2();
        if (finderObject3 == null || objectDesc2 == null) {
            lh4Var = it;
            str = "MicroMsg.Mv.MusicMvPostUI";
            musicMvPostUI = musicMvPostUI2;
            jD1 = -1;
        } else {
            objectDesc2.setDraftObjectId(j16);
            FinderObject finderObject4 = (FinderObject) it.getCustom(0);
            if (finderObject4 == null) {
                finderObject = finderObject3;
            } else {
                finderObject = finderObject3;
                finderObject4.setId(0L);
            }
            LinkedList<q04> linkedList = new LinkedList<>();
            if (string == null || string.length() == 0) {
                str = "MicroMsg.Mv.MusicMvPostUI";
            } else {
                FinderMedia finderMedia = new FinderMedia();
                finderMedia.setUrl(string);
                finderMedia.setThumbUrl(string);
                finderMedia.setMediaType(2);
                objectDesc2.getMedia().add(finderMedia);
                q04 q04VarI = cl2.z.i(finderMedia);
                String string2 = q04VarI.getString(0);
                if (string2 != null && wk5.i0.w(string2, "http", false)) {
                    String string3 = q04VarI.getString(0);
                    if (string3 == null) {
                        string3 = "";
                    }
                    String string4 = q04VarI.getString(18);
                    q04VarI.set(11, string3.concat(string4 == null ? "" : string4));
                }
                String string5 = q04VarI.getString(1);
                str = "MicroMsg.Mv.MusicMvPostUI";
                if (string5 != null && wk5.i0.w(string5, "http", false)) {
                    String string6 = q04VarI.getString(1);
                    if (string6 == null) {
                        string6 = "";
                    }
                    String string7 = q04VarI.getString(19);
                    q04VarI.set(12, string6.concat(string7 == null ? "" : string7));
                }
                String string8 = q04VarI.getString(28);
                if (string8 != null && wk5.i0.w(string8, "http", false)) {
                    String string9 = q04VarI.getString(28);
                    if (string9 == null) {
                        string9 = "";
                    }
                    q04VarI.set(35, string9);
                }
                String string10 = q04VarI.getString(25);
                if (string10 != null && wk5.i0.w(string10, "http", false)) {
                    String string11 = q04VarI.getString(25);
                    if (string11 == null) {
                        string11 = "";
                    }
                    String string12 = q04VarI.getString(26);
                    if (string12 == null) {
                        string12 = "";
                    }
                    q04VarI.set(27, string11.concat(string12));
                }
                String string13 = q04VarI.getString(16);
                if (string13 != null && wk5.i0.w(string13, "http", false)) {
                    String string14 = q04VarI.getString(16);
                    if (string14 == null) {
                        string14 = "";
                    }
                    String string15 = q04VarI.getString(20);
                    if (string15 == null) {
                        string15 = "";
                    }
                    q04VarI.set(23, string14.concat(string15));
                }
                linkedList.add(q04VarI);
            }
            FinderObject finderObject5 = finderObject;
            finderObject5.setObjectType(2);
            finderObject5.setCreatetime((int) (kc.a() / 1000));
            if (s1VarB != null) {
                finderContact = b32.d.i(s1VarB);
                lh4Var = it;
                e0Var = e0Var2;
                musicMvPostUI = musicMvPostUI2;
            } else {
                finderContact = new FinderContact();
                finderContact.setUsername(userName);
                k12.b bVar = k12.b.f285577e;
                lh4Var = it;
                e0Var = e0Var2;
                musicMvPostUI = musicMvPostUI2;
                q12.b bVarT = k12.a.T(bVar, userName, false, 2, null);
                if (bVarT == null || (str2 = bVarT.field_nickname) == null) {
                    str2 = "";
                }
                finderContact.setNickname(str2);
                q12.b bVarT2 = k12.a.T(bVar, userName, false, 2, null);
                if (bVarT2 == null || (str3 = bVarT2.field_avatarUrl) == null) {
                    str3 = "";
                }
                finderContact.setHeadUrl(str3);
                if (s1VarB == null || (str4 = s1VarB.field_signature) == null) {
                    str4 = "";
                }
                finderContact.setSignature(str4);
                Object objM = rg0.j1.u().d().m(y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
                kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
                finderContact.setCoverImgUrl((String) objM);
            }
            finderObject5.setContact(finderContact);
            if (j42.r.f(s1VarB)) {
                finderObject5.setPermissionFlag(131);
            }
            FinderItem finderItem = new FinderItem();
            finderItem.updateFinderObject(finderObject5);
            finderItem.field_clipList = new g04();
            kotlin.jvm.internal.o.d(list);
            for (FinderObject finderObject6 : list) {
                if (finderObject6 != null) {
                    FinderObjectDesc objectDesc3 = finderObject6.getObjectDesc();
                    if ((objectDesc3 == null || (media2 = objectDesc3.getMedia()) == null || (first = media2.getFirst()) == null || first.getMediaType() != 0) ? false : true) {
                        FinderObjectDesc objectDesc4 = finderObject6.getObjectDesc();
                        FinderMedia first2 = (objectDesc4 == null || (media = objectDesc4.getMedia()) == null) ? null : media.getFirst();
                        if (first2 != null) {
                            first2.setMediaType(4);
                        }
                    }
                    FinderObjectDesc objectDesc5 = finderObject6.getObjectDesc();
                    if ((objectDesc5 != null && objectDesc5.getMediaType() == 0) && (objectDesc = finderObject6.getObjectDesc()) != null) {
                        objectDesc.setMediaType(4);
                    }
                    FinderItem finderItemA = FinderItem.Companion.a(finderObject6, 0);
                    finderItemA.setCreateTime(finderObject5.getCreatetime());
                    FinderObjectDesc objectDesc6 = finderItemA.getFeedObject().getObjectDesc();
                    LinkedList<FinderMedia> media3 = objectDesc6 != null ? objectDesc6.getMedia() : null;
                    if (media3 == null || media3.size() <= 0) {
                        finderObject2 = finderObject5;
                        i16 = 0;
                    } else {
                        k14 k14Var = new k14();
                        for (q04 q04Var : cl2.z.h(media3)) {
                            String string16 = q04Var.getString(0);
                            if (string16 != null && wk5.i0.w(string16, "http", false)) {
                                String string17 = q04Var.getString(0);
                                if (string17 == null) {
                                    string17 = "";
                                }
                                String string18 = q04Var.getString(18);
                                q04Var.set(11, string17.concat(string18 == null ? "" : string18));
                            }
                            String string19 = q04Var.getString(1);
                            FinderObject finderObject7 = finderObject5;
                            if (string19 != null && wk5.i0.w(string19, "http", false)) {
                                String string20 = q04Var.getString(1);
                                if (string20 == null) {
                                    string20 = "";
                                }
                                String string21 = q04Var.getString(19);
                                q04Var.set(12, string20.concat(string21 == null ? "" : string21));
                            }
                            String string22 = q04Var.getString(28);
                            if (string22 != null && wk5.i0.w(string22, "http", false)) {
                                String string23 = q04Var.getString(28);
                                if (string23 == null) {
                                    string23 = "";
                                }
                                q04Var.set(35, string23);
                            }
                            String string24 = q04Var.getString(25);
                            if (string24 != null && wk5.i0.w(string24, "http", false)) {
                                String string25 = q04Var.getString(25);
                                if (string25 == null) {
                                    string25 = "";
                                }
                                String string26 = q04Var.getString(26);
                                q04Var.set(27, string25.concat(string26 == null ? "" : string26));
                            }
                            String string27 = q04Var.getString(16);
                            if (string27 != null && wk5.i0.w(string27, "http", false)) {
                                String string28 = q04Var.getString(16);
                                if (string28 == null) {
                                    string28 = "";
                                }
                                String string29 = q04Var.getString(20);
                                q04Var.set(23, string28.concat(string29 == null ? "" : string29));
                            }
                            k14Var.getList(0).add(q04Var);
                            finderObject5 = finderObject7;
                        }
                        finderObject2 = finderObject5;
                        i16 = 0;
                        finderItemA.field_mediaExtList = k14Var;
                    }
                    finderItem.field_clipList.getList(i16).add(FinderItem.Companion.h(finderItemA));
                } else {
                    finderObject2 = finderObject5;
                }
                finderObject5 = finderObject2;
            }
            FinderFeedReportObject finderFeedReportObject = k2.f230403b;
            k2.f230403b = null;
            finderItem.field_reportObject = finderFeedReportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setSendOrExitButtonTime(kc.c());
                finderFeedReportObject.setVideoPostType(2);
                finderFeedReportObject.setPostStage(1);
            }
            FinderFeedReportObject finderFeedReportObject2 = finderItem.field_reportObject;
            if (finderFeedReportObject2 != null) {
                String description = objectDesc2.getDescription();
                finderFeedReportObject2.setDescCount(description != null ? description.length() : 0);
                finderFeedReportObject2.setExistDesc(finderItem.field_reportObject.getDescCount() > 0 ? 1 : 0);
            }
            oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(w6.class).a(to2.c0.class)).C3();
            oh2Var.set(0, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
            oh2Var.set(1, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
            v04 v04VarYa = ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).ya();
            v04VarYa.set(6, Long.valueOf(kc.a()));
            LinkedList list2 = v04VarYa.getList(11);
            if (list2 != null) {
                v04VarYa.getList(11).clear();
                v04VarYa.getList(11).addAll(list2);
            }
            finderItem.setPostInfo(v04VarYa);
            finderItem.setMediaExtList(linkedList);
            finderItem.setPostWaiting();
            jD1 = ((w6) bv4.n0.c(w6.class)).jd().d1(finderItem);
            m2.j("LogPost.FinderPostManager", "MV insertNewFeed " + jD1 + " localId:" + jD1, null);
            finderItem.setLocalId(jD1);
            ah0.v.V(new im2.z(jD1));
            e0Var.c();
            boolean zIsLongVideo = finderItem.isLongVideo();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.B(1253L, 15L, 1L);
            if (zIsLongVideo) {
                g0Var.B(1523L, 15L, 1L);
            }
            ((t2) ((jb0.a0) bv4.n0.c(jb0.a0.class))).getClass();
            FinderPostPagePreviewStruct finderPostPagePreviewStruct = pb4.b.f326500a;
            pb4.b.f326500a = new FinderPostPagePreviewStruct();
            finderItem.trackPost("doMvPost");
        }
        lh4 lh4Var2 = lh4Var;
        lh4Var2.set(4, Long.valueOf(jD1));
        StringBuilder sb6 = new StringBuilder("postData localId");
        sb6.append(lh4Var2.getLong(4));
        sb6.append(" coverLocalPath:");
        MusicMvPostUI musicMvPostUI3 = musicMvPostUI;
        lh4 lh4Var3 = musicMvPostUI3.f142068f;
        sb6.append(lh4Var3 != null ? lh4Var3.getString(2) : null);
        m2.j(str, sb6.toString(), null);
        Intent intent = new Intent(musicMvPostUI3, (Class<?>) MusicMvRouterUI.class);
        intent.addFlags(67108864);
        intent.putExtra("KEY_MUSIC_ROUTER", 5);
        intent.putExtra("key_track_data", lh4Var2.toByteArray());
        intent.putExtra("key_seek_to_start", true);
        musicMvPostUI3.overridePendingTransition(-1, R.anim.f34736ed);
        MusicMvPostUI musicMvPostUI4 = this.f14063d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(musicMvPostUI4, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/MusicMvPostUI$doPost$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/MusicMvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        musicMvPostUI4.startActivity((Intent) arrayList.get(0));
        ie0.a.f(musicMvPostUI4, "com/tencent/mm/plugin/mv/ui/MusicMvPostUI$doPost$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/MusicMvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        musicMvPostUI3.setResult(-1);
        musicMvPostUI3.finish();
        xa3.g0 g0Var2 = xa3.g0.f421913a;
        boolean z16 = musicMvPostUI3.f142073n;
        String strA = xa3.h0.a(lh4Var2);
        MvCreateActionStruct mvCreateActionStructC = g0Var2.c();
        mvCreateActionStructC.f56581q = mvCreateActionStructC.b("PartList", strA, true);
        mvCreateActionStructC.f56580p = z16 ? 1L : 0L;
        mvCreateActionStructC.f56575k = 8L;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
        long j17 = lh4Var2.getLong(4);
        MvCreateActionStruct mvCreateActionStructC2 = g0Var2.c();
        mvCreateActionStructC2.f56575k = 10L;
        xa3.g0.f421917e.put(Long.valueOf(j17), mvCreateActionStructC2);
        return oh5.f0.f319900a;
    }
}
