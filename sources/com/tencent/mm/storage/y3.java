package com.tencent.mm.storage;

import android.content.ContentValues;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/storage/y3;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lcom/tencent/mm/storage/x3;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "compose-image-query_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class y3 extends MvvmStorage<x3> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(jt4.b dbProvider) {
        super(dbProvider);
        kotlin.jvm.internal.o.g(dbProvider, "dbProvider");
    }

    @Override // com.tencent.mm.sdk.storage.mvvm.MvvmStorage, ht4.a1
    /* renamed from: B3 */
    public String getF366429h() {
        return "MicroMsg.CropCenterStorage";
    }

    public final void L3(String roomId) {
        kotlin.jvm.internal.o.g(roomId, "roomId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropCenterStorage", "deleteImageByRoomId >> roomId: ".concat(roomId), null);
        ContentValues contentValues = new ContentValues();
        contentValues.put("chat_room_id", roomId);
        x3 x3Var = (x3) G3(contentValues, kotlin.jvm.internal.i0.a(x3.class));
        if (x3Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CropCenterStorage", "deleteImageByRoomId >> roomId: " + roomId + ", cropImage: " + x3Var.field_crop_image_path, null);
            MvvmStorage.F3(this, x3Var, false, false, 6, null);
        }
    }
}
