package dl2;

import android.content.ContentValues;
import bv4.n0;
import com.tencent.mm.autogen.events.FinderDraftOpEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dl.cb;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.k14;
import wq4.q04;
import wq4.s61;

/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a */
    public static final n f214857a = new n();

    public final void a(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        FinderObjectDesc objectDesc = draftItem.y0().getFeedObject().getObjectDesc();
        LinkedList<FinderMedia> media = objectDesc != null ? objectDesc.getMedia() : null;
        if (media == null || media.size() <= 0) {
            return;
        }
        k14 k14Var = new k14();
        for (q04 q04Var : cl2.z.h(media)) {
            StringBuilder sb6 = new StringBuilder();
            String string = q04Var.getString(16);
            String str = "";
            if (string == null) {
                string = "";
            }
            sb6.append(string);
            String string2 = q04Var.getString(20);
            if (string2 == null) {
                string2 = "";
            }
            sb6.append(string2);
            q04Var.set(23, sb6.toString());
            StringBuilder sb7 = new StringBuilder();
            String string3 = q04Var.getString(41);
            if (string3 == null) {
                string3 = "";
            }
            sb7.append(string3);
            String string4 = q04Var.getString(42);
            if (string4 == null) {
                string4 = "";
            }
            sb7.append(string4);
            q04Var.set(40, sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            String string5 = q04Var.getString(0);
            if (string5 == null) {
                string5 = "";
            }
            sb8.append(string5);
            String string6 = q04Var.getString(18);
            if (string6 == null) {
                string6 = "";
            }
            sb8.append(string6);
            q04Var.set(11, sb8.toString());
            StringBuilder sb9 = new StringBuilder();
            String string7 = q04Var.getString(1);
            if (string7 == null) {
                string7 = "";
            }
            sb9.append(string7);
            String string8 = q04Var.getString(19);
            if (string8 == null) {
                string8 = "";
            }
            sb9.append(string8);
            q04Var.set(12, sb9.toString());
            String string9 = q04Var.getString(28);
            if (string9 == null) {
                string9 = "";
            }
            q04Var.set(35, string9);
            StringBuilder sb10 = new StringBuilder();
            String string10 = q04Var.getString(25);
            if (string10 == null) {
                string10 = "";
            }
            sb10.append(string10);
            String string11 = q04Var.getString(26);
            if (string11 == null) {
                string11 = "";
            }
            sb10.append(string11);
            q04Var.set(27, sb10.toString());
            StringBuilder sb11 = new StringBuilder();
            String string12 = q04Var.getString(62);
            if (string12 == null) {
                string12 = "";
            }
            sb11.append(string12);
            String string13 = q04Var.getString(63);
            if (string13 != null) {
                str = string13;
            }
            sb11.append(str);
            q04Var.set(65, sb11.toString());
            k14Var.getList(0).add(q04Var);
        }
        draftItem.y0().field_mediaExtList = k14Var;
    }

    public final boolean b(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateOrCreateLocalDraft, " + draftItem.E0(), null);
        m mVarWc = ((w6) n0.c(w6.class)).Wc();
        long j16 = draftItem.field_localId;
        if (j16 == 0) {
            long jS0 = mVarWc.S0(draftItem);
            FinderDraftOpEvent finderDraftOpEvent = new FinderDraftOpEvent();
            cb cbVar = finderDraftOpEvent.f51618g;
            cbVar.f212482a = 100;
            cbVar.f212483b = jS0;
            finderDraftOpEvent.e();
            m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateOrCreateLocalDraft save all, " + draftItem.E0(), null);
            return true;
        }
        e30 e30VarO0 = mVarWc.O0(j16);
        if (e30VarO0 != null && e30VarO0.field_version <= draftItem.field_version) {
            mVarWc.e1(j16, draftItem);
            m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateOrCreateLocalDraft save id, " + draftItem.E0(), null);
            return true;
        }
        StringBuilder sb6 = new StringBuilder("Finder.LogPost updateOrCreateLocalDraft cannot update, exist:");
        sb6.append(e30VarO0 != null);
        sb6.append(", version:");
        sb6.append((e30VarO0 != null ? e30VarO0.field_version : 0) <= draftItem.field_version);
        m2.j("Finder.FinderDraftStorageLogic", sb6.toString(), null);
        return false;
    }

    public final void c(e30 draftItem, FinderObject svrFinderObj) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        kotlin.jvm.internal.o.g(svrFinderObj, "svrFinderObj");
        m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updatePostSvrDraft, " + draftItem.E0(), null);
        m mVarWc = ((w6) n0.c(w6.class)).Wc();
        long j16 = draftItem.field_localId;
        e30 e30VarO0 = mVarWc.O0(j16);
        if (e30VarO0 != null && e30VarO0.field_version > draftItem.field_version) {
            m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updatePostSvrDraft, just save id", null);
            draftItem.field_objectId = svrFinderObj.getId();
            mVarWc.e1(j16, draftItem);
        } else {
            if (e30VarO0 == null) {
                m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updatePostSvrDraft, deleted", null);
                return;
            }
            m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updatePostSvrDraft, overwrite", null);
            draftItem.field_localFlag = 4;
            draftItem.field_objectId = svrFinderObj.getId();
            draftItem.L = FinderItem.Companion.c(svrFinderObj, null, draftItem.field_localId);
            a(draftItem);
            mVarWc.e1(draftItem.field_localId, draftItem);
        }
    }

    public final ArrayList d(List svrFinderObjs) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        kotlin.jvm.internal.o.g(svrFinderObjs, "svrFinderObjs");
        m mVarWc = ((w6) n0.c(w6.class)).Wc();
        ArrayList arrayList = new ArrayList();
        Iterator it = svrFinderObjs.iterator();
        while (it.hasNext()) {
            FinderObject finderObject = (FinderObject) it.next();
            e30 e30VarR0 = mVarWc.R0(finderObject.getId());
            n nVar = f214857a;
            if (e30VarR0 == null) {
                e30 e30Var = new e30();
                e30Var.field_localFlag = 4;
                s61 s61Var = new s61();
                s61Var.set(0, finderObject);
                e30Var.field_finderItem = s61Var;
                e30Var.field_objectType = finderObject.getObjectType();
                e30Var.field_postIntent = "";
                e30Var.field_originMvInfo = null;
                e30Var.field_objectId = finderObject.getId();
                e30Var.field_markDeleted = 0;
                e30Var.field_version = 0;
                nVar.a(e30Var);
                mVarWc.S0(e30Var);
                arrayList.add(e30Var);
                m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateSvrDrafts, create, " + e30Var.E0(), null);
            } else if (e30VarR0.field_markDeleted == 0) {
                if ((4 & e30VarR0.field_localFlag) != 0) {
                    e30VarR0.L = FinderItem.Companion.c(finderObject, null, e30VarR0.field_localId);
                    nVar.a(e30VarR0);
                    long id6 = finderObject.getId();
                    e30VarR0.F0();
                    ContentValues contentValuesConvertTo = e30VarR0.convertTo();
                    contentValuesConvertTo.remove("rowid");
                    mVarWc.f214855i.e("FinderDraftItem", contentValuesConvertTo, "objectId=?", new String[]{"" + id6});
                    m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateSvrDrafts, update, " + e30VarR0.E0(), null);
                } else {
                    m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateSvrDrafts, drop, " + e30VarR0.E0(), null);
                }
                arrayList.add(e30VarR0);
            }
            FinderObjectDesc objectDesc = finderObject.getObjectDesc();
            if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                m2.j("Finder.FinderDraftStorageLogic", "Finder.LogPost updateSvrDrafts, full_cover_url:" + finderMedia.getFull_cover_url() + " full_cover_url_token:" + finderMedia.getFull_cover_url_token(), null);
            }
        }
        return arrayList;
    }
}
