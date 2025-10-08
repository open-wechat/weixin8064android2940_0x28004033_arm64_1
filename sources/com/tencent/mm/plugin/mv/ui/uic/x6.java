package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;
import com.tencent.mm.autogen.mmdata.rpt.MvCreateActionStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.storage.h30;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.ui.component.UIComponent;
import dl.cb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nt0.kc;
import wq4.f72;
import wq4.g04;
import wq4.lh4;
import wq4.rm0;
import wq4.s61;
import wq4.v04;

/* loaded from: classes2.dex */
public final class x6 extends UIComponent {

    /* renamed from: d */
    public final String f142715d;

    /* renamed from: e */
    public final int f142716e;

    /* renamed from: f */
    public final int f142717f;

    /* renamed from: g */
    public final int f142718g;

    /* renamed from: h */
    public lh4 f142719h;

    /* renamed from: i */
    public boolean f142720i;

    /* renamed from: m */
    public final int f142721m;

    /* renamed from: n */
    public int f142722n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142715d = "MicroMsg.Mv.MusicMvSaveDraftUIC";
        this.f142716e = 1;
        this.f142717f = 2;
        this.f142718g = 10031;
        this.f142722n = 2;
        this.f142721m = getIntent().getIntExtra("key_mv_from_scene", 0);
    }

    public final void B3(lh4 lh4Var, boolean z16, int i16) {
        FinderObject finderObject;
        FinderObjectDesc objectDesc;
        FinderObject finderObject2;
        FinderObjectDesc objectDesc2;
        FinderObject finderObject3;
        FinderObjectDesc objectDesc3;
        f72 mvInfo;
        this.f142722n = i16;
        f72 mvInfo2 = null;
        if (!z16) {
            int i17 = this.f142721m;
            if (i16 == 7 && i17 != 1) {
                getActivity().finish();
                return;
            }
            Intent intent = new Intent(getActivity(), (Class<?>) MusicMvRouterUI.class);
            intent.addFlags(67108864);
            intent.putExtra("KEY_MUSIC_ROUTER", 4);
            getActivity().overridePendingTransition(-1, R.anim.ed);
            AppCompatActivity activity = getActivity();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSaveDraftUIC", "doBack", "(Lcom/tencent/mm/protocal/protobuf/MusicMvData;ZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSaveDraftUIC", "doBack", "(Lcom/tencent/mm/protocal/protobuf/MusicMvData;ZI)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            getActivity().finish();
            if (i17 == 1) {
                ca3.t.g().a().stopPlay();
            }
            fk2.k2.f230402a.B(i16, null);
            return;
        }
        this.f142719h = lh4Var;
        boolean z17 = !((lh4Var == null || (finderObject3 = (FinderObject) lh4Var.getCustom(0)) == null || (objectDesc3 = finderObject3.getObjectDesc()) == null || (mvInfo = objectDesc3.getMvInfo()) == null || mvInfo.getInteger(6) != 1) ? false : true);
        if (i16 == 2 || z17) {
            lh4 lh4Var2 = this.f142719h;
            if (lh4Var2 != null && (finderObject = (FinderObject) lh4Var2.getCustom(0)) != null && (objectDesc = finderObject.getObjectDesc()) != null) {
                mvInfo2 = objectDesc.getMvInfo();
            }
            if (mvInfo2 != null) {
                mvInfo2.set(7, 0);
            }
        } else if (i16 == 4 || i16 == 7) {
            lh4 lh4Var3 = this.f142719h;
            if (lh4Var3 != null && (finderObject2 = (FinderObject) lh4Var3.getCustom(0)) != null && (objectDesc2 = finderObject2.getObjectDesc()) != null) {
                mvInfo2 = objectDesc2.getMvInfo();
            }
            if (mvInfo2 != null) {
                mvInfo2.set(7, 2);
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getActivity(), 1, true);
        i1Var.s(true);
        i1Var.q(getResources().getString(R.string.h4p), 17, getResources().getDimensionPixelSize(R.dimen.ja));
        i1Var.l(getContext().getResources().getColor(R.color.a0));
        i1Var.f198461i = new u6(this);
        i1Var.f198469q = new v6(this, lh4Var, i1Var);
        i1Var.f198453d = w6.f142702d;
        i1Var.u();
    }

    public final void C3(boolean z16, boolean z17, lh4 lh4Var) {
        g04 g04Var;
        LinkedList list;
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderObjectDesc objectDesc2;
        LinkedList<FinderMedia> media2;
        e30 e30VarB;
        if (z16) {
            if (np2.c.e(getContext()).length() == 0) {
                bv4.m mVarC = bv4.n0.c(pp2.f5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                if (pp2.f5.ca((pp2.f5) mVarC, getActivity(), null, null, null, 12, null)) {
                    Intent intent = new Intent();
                    intent.setClassName(getActivity(), "com.tencent.mm.plugin.finder.ui.FinderCreateContactUI");
                    intent.putExtra("key_create_scene", 7);
                    intent.putExtra("key_router_to_profile", false);
                    intent.putExtra("key_mv_status", 1);
                    getActivity().startActivityForResult(intent, this.f142718g);
                    return;
                }
                return;
            }
        }
        fk2.k2.f230402a.B(this.f142722n, null);
        if (lh4Var != null) {
            lh4 lh4Var2 = z17 ? lh4Var : null;
            if (lh4Var2 != null) {
                bb3.h1.f14026a.b(lh4Var2);
                long j16 = (lh4Var2.getLong(4) <= 0 || (e30VarB = h30.f119748a.b(lh4Var2.getLong(4))) == null) ? 0L : e30VarB.field_objectId;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderDraftLogic", "saveDraftItem :" + lh4Var2.getLong(4), null);
                e30 e30Var = new e30();
                e30Var.field_objectId = j16;
                e30Var.field_createTime = kc.e();
                e30Var.field_localFlag = 1;
                s61 s61Var = new s61();
                s61Var.set(0, (FinderObject) lh4Var2.getCustom(0));
                FinderObject finderObject = (FinderObject) s61Var.getCustom(0);
                if (finderObject != null) {
                    finderObject.setId(0L);
                }
                FinderObject finderObject2 = (FinderObject) s61Var.getCustom(0);
                if (finderObject2 != null) {
                    finderObject2.setCreatetime(kc.e());
                }
                FinderObject finderObject3 = (FinderObject) s61Var.getCustom(0);
                if (finderObject3 != null && (objectDesc2 = finderObject3.getObjectDesc()) != null && (media2 = objectDesc2.getMedia()) != null) {
                    media2.clear();
                }
                String string = lh4Var2.getString(2);
                if (!(string == null || string.length() == 0)) {
                    FinderMedia finderMedia = new FinderMedia();
                    finderMedia.setUrl(lh4Var2.getString(2));
                    finderMedia.setThumbUrl(lh4Var2.getString(2));
                    finderMedia.setMediaType(2);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderDraftLogic", "saveDraftItem :" + finderMedia.getUrl() + " thumbUrl:" + finderMedia.getThumbUrl(), null);
                    FinderObject finderObject4 = (FinderObject) s61Var.getCustom(0);
                    if (finderObject4 != null && (objectDesc = finderObject4.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null) {
                        media.add(finderMedia);
                    }
                }
                s61Var.set(1, new rm0());
                LinkedList<FinderObject> list2 = lh4Var2.getList(1);
                if (!(list2 == null || list2.isEmpty())) {
                    rm0 rm0Var = (rm0) s61Var.getCustom(1);
                    if (rm0Var != null) {
                        rm0Var.set(8, new g04());
                    }
                    if (list2 != null) {
                        for (FinderObject finderObject5 : list2) {
                            s61 s61Var2 = new s61();
                            s61Var2.set(0, finderObject5);
                            rm0 rm0Var2 = (rm0) s61Var.getCustom(1);
                            if (rm0Var2 != null && (g04Var = (g04) rm0Var2.getCustom(8)) != null && (list = g04Var.getList(0)) != null) {
                                list.add(s61Var2);
                            }
                        }
                    }
                }
                e30Var.field_finderItem = s61Var;
                v04 v04VarYa = ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).ya();
                FinderItem finderItemY0 = e30Var.y0();
                v04VarYa.set(6, Long.valueOf(kc.a()));
                finderItemY0.setPostInfo(v04VarYa);
                e30Var.field_originMvInfo = (f72) lh4Var2.getCustom(5);
                e30Var.field_objectType = 2;
                String string2 = lh4Var2.getString(2);
                if (string2 != null && wk5.i0.w(string2, "http", false)) {
                    dl2.n.f214857a.a(e30Var);
                }
                long jS0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Wc().S0(e30Var);
                FinderDraftOpEvent finderDraftOpEvent = new FinderDraftOpEvent();
                cb cbVar = finderDraftOpEvent.f51618g;
                cbVar.f212482a = 100;
                cbVar.f212483b = jS0;
                finderDraftOpEvent.e();
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
                im2.e0.f270956a.c();
                tw4.u7.i(getActivity(), getString(R.string.y7), R.raw.icons_filled_done);
            }
        }
        Intent intent2 = new Intent(getActivity(), (Class<?>) MusicMvRouterUI.class);
        intent2.addFlags(67108864);
        intent2.putExtra("KEY_MUSIC_ROUTER", 4);
        AppCompatActivity activity = getActivity();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/uic/MusicMvSaveDraftUIC", "doDraft", "(ZZLcom/tencent/mm/protocal/protobuf/MusicMvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/mv/ui/uic/MusicMvSaveDraftUIC", "doDraft", "(ZZLcom/tencent/mm/protocal/protobuf/MusicMvData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        getActivity().finish();
        if (this.f142721m == 1) {
            ca3.t.g().a().stopPlay();
        }
        xa3.g0 g0Var = xa3.g0.f421913a;
        boolean z18 = this.f142720i;
        String strA = xa3.h0.a(lh4Var);
        MvCreateActionStruct mvCreateActionStructC = g0Var.c();
        mvCreateActionStructC.f56576l = z17 ? 1L : 0L;
        mvCreateActionStructC.f56581q = mvCreateActionStructC.b("PartList", strA, true);
        mvCreateActionStructC.f56580p = z18 ? 1L : 0L;
        mvCreateActionStructC.f56575k = 9L;
        mvCreateActionStructC.k();
        mvCreateActionStructC.o();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.f142718g) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f142715d, "callback create finder contact draft", null);
            lh4 lh4Var = this.f142719h;
            if (lh4Var != null) {
                C3(false, true, lh4Var);
            }
        }
    }
}
