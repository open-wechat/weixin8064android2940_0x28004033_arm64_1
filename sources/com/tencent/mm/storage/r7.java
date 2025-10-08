package com.tencent.mm.storage;

import android.content.ContentValues;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f183759d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f183760e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f183759d = j16;
        this.f183760e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r7(this.f183759d, this.f183760e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r7 r7Var = (r7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ug0.i iVar = ug0.k.f372754h;
        l2 l2Var = (l2) ((q7) iVar.a(q7.class)).C3(l2.class);
        String roomId = this.f183760e;
        kotlin.jvm.internal.o.g(roomId, "roomId");
        StringBuilder sb6 = new StringBuilder("deleteImageByMsgIdAndRoomId >> msgId: ");
        long j16 = this.f183759d;
        sb6.append(j16);
        sb6.append(", roomId: ");
        sb6.append(roomId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", sb6.toString(), null);
        ContentValues contentValues = new ContentValues();
        contentValues.put("chat_room_id", roomId);
        contentValues.put("msg_id", Long.valueOf(j16));
        k2 k2Var = (k2) l2Var.G3(contentValues, kotlin.jvm.internal.i0.a(k2.class));
        if (k2Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ClsLabelInfoStorage", "deleteImageByMsgIdAndRoomId, find to delete >> msgId: " + j16 + ", scanImage path: " + k2Var.field_origin_image_path, null);
            MvvmStorage.F3(l2Var, k2Var, false, false, 4, null);
            str = k2Var.field_origin_image_path;
        } else {
            str = null;
        }
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "deleteImage find it>> msgId: " + j16 + ", scanImagePath: " + str, null);
            n8 n8Var = (n8) ((q7) iVar.a(q7.class)).C3(n8.class);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("chat_room_id", roomId);
            m8 m8Var = (m8) n8Var.G3(contentValues2, kotlin.jvm.internal.i0.a(m8.class));
            if (m8Var != null && kotlin.jvm.internal.o.b(m8Var.field_last_image_path, str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageQueryStorage", "delete image is the last image", null);
                ArrayList arrayList = (ArrayList) ((l2) ((q7) iVar.a(q7.class)).C3(l2.class)).M3(roomId, "1", 0, 1);
                if (!arrayList.isEmpty()) {
                    n8 n8Var2 = (n8) ((q7) iVar.a(q7.class)).C3(n8.class);
                    String field_origin_image_path = ((k2) arrayList.get(0)).field_origin_image_path;
                    kotlin.jvm.internal.o.f(field_origin_image_path, "field_origin_image_path");
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put("chat_room_id", roomId);
                    m8 m8Var2 = (m8) n8Var2.G3(contentValues3, kotlin.jvm.internal.i0.a(m8.class));
                    if (m8Var2 != null) {
                        m8Var2.field_last_image_path = field_origin_image_path;
                        MvvmStorage.K3(n8Var2, m8Var2, false, false, 6, null);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
