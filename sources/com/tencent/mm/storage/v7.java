package com.tencent.mm.storage;

import android.content.ContentValues;
import com.tencent.mm.api.QueryImageData;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class v7 {

    /* renamed from: a */
    public static final v7 f183842a = new v7();

    public final void a() {
        androidx.lifecycle.c1 c1VarA;
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_IMAGE_QUERY_DATA_DB_VERSION_INT;
        Object objM = r2VarD.m(y2Var, 0);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.j1.u().h() + "mediaOpt/imageQuery/dbFolder/");
        sb6.append("image_query_table.db");
        String string = sb6.toString();
        fs4.l.f233248i = (long) iIntValue;
        if (iIntValue != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "diff sql version\uff0c delete sql file, " + iIntValue + ", 2", null);
            com.tencent.mm.vfs.w6.f(rg0.j1.u().h() + "mediaOpt/imageQuery/dbFolder/");
            fs4.l.f233249j = (long) 1;
        } else {
            fs4.l.f233249j = 2;
        }
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        if (((q7) c1VarA).B3(string)) {
            rg0.j1.u().d().x(y2Var, 2);
        }
    }

    public final void b(String scanPath) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(scanPath, "scanPath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "deleteImageByScanPath >> ".concat(scanPath), null);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", "deleteClsByScanImagePath >> ".concat(scanPath), null);
        ContentValues contentValues = new ContentValues();
        contentValues.put("hd_image_path", scanPath);
        k2 k2Var = (k2) l2Var.G3(contentValues, kotlin.jvm.internal.i0.a(k2.class));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "deleteImageByScanPath >> " + (k2Var != null ? MvvmStorage.F3(l2Var, k2Var, false, false, 4, null) : 0), null);
    }

    public final boolean c(QueryImageData imageData, String chatRoomId) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        k2 k2Var = new k2();
        k2Var.field_chat_room_id = chatRoomId;
        k2Var.field_hd_image_path = imageData.f50557f;
        k2Var.field_timestamp = imageData.f50556e;
        k2Var.field_origin_image_path = imageData.f50558g;
        String str = imageData.f50559h;
        k2Var.field_crop_label_id = str;
        k2Var.field_ocr_result = imageData.f50561m;
        k2Var.field_is_recognize = "0";
        k2Var.field_label_id = str;
        k2Var.field_msg_id = imageData.f50555d;
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        boolean zI3 = MvvmStorage.I3(((q7) c1VarA).C3(l2.class), k2Var, false, false, false, 14, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "insertCustomClsInfo >> " + imageData.f50558g + " result: " + zI3, null);
        return zI3;
    }

    public final ArrayList d(String roomId, String isRes) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(roomId, "roomId");
        kotlin.jvm.internal.o.g(isRes, "isRes");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        lt4.i iVarD = new lt4.m0("chat_room_id", roomId).d(new lt4.m0("is_recognize", isRes));
        lt4.d0 d0VarI = gl.a2.f248120p.i();
        d0VarI.f300464c = "MicroMsg.ClsLabelInfoStorage";
        d0VarI.f300465d = iVarD;
        d0VarI.f300467f = ph5.b0.c(gl.a2.f248121q.u());
        List<k2> listK = d0VarI.a().k(l2Var.f182664g.L2(), k2.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", "getClsImageListByIsRec select result: " + ((ArrayList) listK).size(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "selectAllOldNoRecData >> " + roomId + ' ' + ((ArrayList) listK).size(), null);
        ArrayList arrayList = new ArrayList();
        for (k2 k2Var : listK) {
            arrayList.add(new QueryImageData(k2Var.field_timestamp, k2Var.field_msg_id, k2Var.field_chat_room_id, k2Var.field_hd_image_path, k2Var.field_origin_image_path, k2Var.field_label_id, k2Var.field_crop_label_id, k2Var.field_ocr_result));
        }
        return arrayList;
    }

    public final List e(String labelId, String chatRoomId) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(labelId, "labelId");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        String labelId2 = "'%#" + labelId + "#%'";
        kotlin.jvm.internal.o.g(labelId2, "labelId");
        lt4.i iVarD = new lt4.m0("chat_room_id", chatRoomId).d(new lt4.q0("label_id", labelId2));
        lt4.d0 d0VarI = gl.a2.f248120p.i();
        d0VarI.f300464c = "MicroMsg.ClsLabelInfoStorage";
        d0VarI.f300465d = iVarD;
        List listK = d0VarI.a().k(l2Var.f182664g.L2(), k2.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", "select result: " + ((ArrayList) listK).size(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "result >> size: " + ((ArrayList) listK).size(), null);
        return listK;
    }

    public final ArrayList f(String roomId, int i16, int i17) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(roomId, "roomId");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        List<k2> listM3 = ((l2) ((q7) c1VarA).C3(l2.class)).M3(roomId, "1", i17, i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "selectClsImageListIsRe >> " + roomId + ' ' + ((ArrayList) listM3).size(), null);
        ArrayList arrayList = new ArrayList();
        for (k2 k2Var : listM3) {
            arrayList.add(new QueryImageData(k2Var.field_timestamp, k2Var.field_msg_id, k2Var.field_chat_room_id, k2Var.field_hd_image_path, k2Var.field_origin_image_path, k2Var.field_label_id, k2Var.field_crop_label_id, k2Var.field_ocr_result));
        }
        return arrayList;
    }

    public final ArrayList g(String roomId) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(roomId, "roomId");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        y3 y3Var = (y3) ((q7) c1VarA).C3(y3.class);
        lt4.m0 m0Var = new lt4.m0("chat_room_id", roomId);
        lt4.d0 d0VarI = gl.g2.f249599h.i();
        d0VarI.f300465d = m0Var;
        List<x3> listK = d0VarI.a().k(y3Var.f182664g.L2(), x3.class);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropCenterStorage", "getCropImagePathByRoomId >> " + roomId + " : " + ((ArrayList) listK).size(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "selectCropCenterImage >> " + roomId + ' ' + ((ArrayList) listK).size(), null);
        ArrayList arrayList = new ArrayList();
        for (x3 x3Var : listK) {
            String field_label_id = x3Var.field_label_id;
            kotlin.jvm.internal.o.f(field_label_id, "field_label_id");
            String field_crop_image_path = x3Var.field_crop_image_path;
            kotlin.jvm.internal.o.f(field_crop_image_path, "field_crop_image_path");
            arrayList.add(new yo.a(field_label_id, field_crop_image_path));
        }
        return arrayList;
    }

    public final m8 h(String roomId) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(roomId, "roomId");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        n8 n8Var = (n8) ((q7) c1VarA).C3(n8.class);
        ContentValues contentValues = new ContentValues();
        contentValues.put("chat_room_id", roomId);
        m8 m8Var = (m8) n8Var.G3(contentValues, kotlin.jvm.internal.i0.a(m8.class));
        StringBuilder sb6 = new StringBuilder("history result >> json: ");
        sb6.append(m8Var != null ? m8Var.field_cluster_history_data : null);
        sb6.append(" , lastImage: ");
        sb6.append(m8Var != null ? m8Var.field_last_image_path : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", sb6.toString(), null);
        return m8Var;
    }

    public final void i(String chatRoomId, String labelId, String cropImagePath, String originPath) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        kotlin.jvm.internal.o.g(labelId, "labelId");
        kotlin.jvm.internal.o.g(cropImagePath, "cropImagePath");
        kotlin.jvm.internal.o.g(originPath, "originPath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "updateCropCenterImageInfo: " + cropImagePath + " >> label id: " + labelId, null);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        y3 y3Var = (y3) ((q7) c1VarA).C3(y3.class);
        ContentValues contentValues = new ContentValues();
        contentValues.put("chat_room_id", chatRoomId);
        contentValues.put("label_id", labelId);
        x3 x3Var = (x3) y3Var.G3(contentValues, kotlin.jvm.internal.i0.a(x3.class));
        if (x3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropCenterStorage", "update crop center label >>  room:" + chatRoomId + ", label: " + labelId, null);
            x3Var.field_crop_image_path = cropImagePath;
            x3Var.field_origin_image_path = originPath;
            MvvmStorage.K3(y3Var, x3Var, false, false, 6, null);
            return;
        }
        x3 x3Var2 = new x3();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropCenterStorage", "add crop center label >>  room:" + chatRoomId + ", label: " + labelId, null);
        x3Var2.field_chat_room_id = chatRoomId;
        x3Var2.field_crop_image_path = cropImagePath;
        x3Var2.field_label_id = labelId;
        x3Var2.field_origin_image_path = originPath;
        MvvmStorage.I3(y3Var, x3Var2, false, false, false, 14, null);
    }

    public final void j(QueryImageData imageData, String chatRoomId) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "updateImageClusterLabel: " + imageData.f50558g + " >> label id: " + imageData.f50560i, null);
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        String str = imageData.f50558g;
        kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
        String str2 = imageData.f50560i;
        kotlin.jvm.internal.o.f(str2, "getCropLabelId(...)");
        String str3 = imageData.f50559h;
        kotlin.jvm.internal.o.f(str3, "getLabelId(...)");
        ContentValues contentValues = new ContentValues();
        contentValues.put("chat_room_id", chatRoomId);
        contentValues.put("origin_image_path", str);
        k2 k2Var = (k2) l2Var.G3(contentValues, kotlin.jvm.internal.i0.a(k2.class));
        if (k2Var != null) {
            k2Var.field_crop_label_id = str2;
            k2Var.field_is_recognize = "1";
            k2Var.field_label_id = str3;
            MvvmStorage.K3(l2Var, k2Var, false, false, 6, null);
        }
    }

    public final void k(QueryImageData imageData, String chatRoomId) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(imageData, "imageData");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        Thread.currentThread().getName();
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(q7.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(q7.class);
        }
        l2 l2Var = (l2) ((q7) c1VarA).C3(l2.class);
        String str = imageData.f50558g;
        kotlin.jvm.internal.o.f(str, "getScanImagePath(...)");
        String str2 = imageData.f50559h;
        kotlin.jvm.internal.o.f(str2, "getLabelId(...)");
        String str3 = imageData.f50561m;
        kotlin.jvm.internal.o.f(str3, "getOcrResult(...)");
        ContentValues contentValues = new ContentValues();
        contentValues.put("chat_room_id", chatRoomId);
        contentValues.put("origin_image_path", str);
        k2 k2Var = (k2) l2Var.G3(contentValues, kotlin.jvm.internal.i0.a(k2.class));
        if (k2Var != null) {
            k2Var.field_label_id = str2;
            k2Var.field_ocr_result = str3;
            k2Var.field_is_recognize = "1";
            MvvmStorage.K3(l2Var, k2Var, false, false, 6, null);
        }
    }
}
