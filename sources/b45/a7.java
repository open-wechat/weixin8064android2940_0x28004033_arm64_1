package b45;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXDynamicVideoMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXGameVideoFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.r07;
import wq4.sr5;

/* loaded from: classes7.dex */
public final class a7 {

    /* renamed from: a, reason: collision with root package name */
    public static final a7 f11973a = new a7();

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f11974b;

    public static final void a(a7 a7Var, rn0.q qVar, r07 r07Var) {
        a7Var.getClass();
        tn0.a aVar = new tn0.a();
        if (r07Var != null) {
            aVar.f365969b = r07Var.f408623m;
            qVar.B2 = r07Var.f408624n;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "sendSecretAppMsg isSecretMsg: " + aVar.f365969b + ", forwardFlag: " + qVar.B2, null);
        }
        qVar.f(aVar);
    }

    public static /* synthetic */ com.tencent.mm.pluginsdk.model.app.a i(a7 a7Var, boolean z16, String str, String str2, h6 h6Var, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            str2 = "";
        }
        if ((i16 & 8) != 0) {
            h6Var = null;
        }
        return a7Var.h(z16, str, str2, h6Var);
    }

    public static final void l(Context context, Intent intent, com.tencent.mm.pluginsdk.model.app.m app, WXMediaMessage wXMediaMessage, LinkedList linkedList, int i16, boolean z16, boolean z17, String pkgName, int i17, String str, int i18, g6 g6Var, h6 h6Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(app, "app");
        kotlin.jvm.internal.o.g(pkgName, "pkgName");
        if (wXMediaMessage == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendWXMediaMessageHelper", "sendWXMediaMessage fail, WXMediaMessage = null", null);
            if (g6Var != null) {
                ((b5) g6Var).b(3, "cb_msg_is_null");
                return;
            }
            return;
        }
        if (linkedList == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendWXMediaMessageHelper", "sendWXMediaMessage fail, toUserList is Empty", null);
            if (g6Var != null) {
                ((b5) g6Var).b(3, "cb_key_user_list_is_empty");
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendWXMediaMessageHelper", "sendWXMediaMessage  type:" + wXMediaMessage.getType() + "  scene:" + i18, null);
        a7 a7Var = f11973a;
        if (i18 != 2) {
            a7Var.d(context, intent, app, wXMediaMessage, linkedList, i16, z16, z17, pkgName, i17, str, i18, g6Var, h6Var);
            return;
        }
        w6 w6Var = new w6(context, intent, app, wXMediaMessage, linkedList, i16, z16, z17, pkgName, i17, str, i18, g6Var);
        WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
        if (iMediaObject instanceof WXImageObject) {
            kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXImageObject");
            WXImageObject wXImageObject = (WXImageObject) iMediaObject;
            String imagePath = wXImageObject.imagePath;
            kotlin.jvm.internal.o.f(imagePath, "imagePath");
            a7Var.c(imagePath, new i6(wXImageObject, w6Var));
            return;
        }
        if (iMediaObject instanceof WXFileObject) {
            kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXFileObject");
            WXFileObject wXFileObject = (WXFileObject) iMediaObject;
            String filePath = wXFileObject.filePath;
            kotlin.jvm.internal.o.f(filePath, "filePath");
            a7Var.c(filePath, new j6(wXFileObject, w6Var));
            return;
        }
        if (iMediaObject instanceof WXEmojiObject) {
            kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXEmojiObject");
            WXEmojiObject wXEmojiObject = (WXEmojiObject) iMediaObject;
            String emojiPath = wXEmojiObject.emojiPath;
            kotlin.jvm.internal.o.f(emojiPath, "emojiPath");
            a7Var.c(emojiPath, new k6(wXEmojiObject, w6Var));
            return;
        }
        if (iMediaObject instanceof WXVideoFileObject) {
            kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXVideoFileObject");
            WXVideoFileObject wXVideoFileObject = (WXVideoFileObject) iMediaObject;
            String filePath2 = wXVideoFileObject.filePath;
            kotlin.jvm.internal.o.f(filePath2, "filePath");
            a7Var.c(filePath2, new l6(wXVideoFileObject, w6Var));
            return;
        }
        if (iMediaObject instanceof WXGameVideoFileObject) {
            kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXGameVideoFileObject");
            WXGameVideoFileObject wXGameVideoFileObject = (WXGameVideoFileObject) iMediaObject;
            String filePath3 = wXGameVideoFileObject.filePath;
            kotlin.jvm.internal.o.f(filePath3, "filePath");
            a7Var.c(filePath3, new m6(wXGameVideoFileObject, w6Var));
            return;
        }
        if (iMediaObject instanceof WXAppExtendObject) {
            kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXAppExtendObject");
            WXAppExtendObject wXAppExtendObject = (WXAppExtendObject) iMediaObject;
            String filePath4 = wXAppExtendObject.filePath;
            kotlin.jvm.internal.o.f(filePath4, "filePath");
            a7Var.c(filePath4, new n6(wXAppExtendObject, w6Var));
            return;
        }
        if (!(iMediaObject instanceof WXMusicVideoObject)) {
            w6Var.invoke(0);
            return;
        }
        kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject");
        WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) iMediaObject;
        String hdAlbumThumbFilePath = wXMusicVideoObject.hdAlbumThumbFilePath;
        kotlin.jvm.internal.o.f(hdAlbumThumbFilePath, "hdAlbumThumbFilePath");
        a7Var.c(hdAlbumThumbFilePath, new o6(wXMusicVideoObject, w6Var));
    }

    public final void b(h21.b5 b5Var, rn0.q qVar, r07 r07Var, h6 h6Var) {
        sr5 sr5Var;
        rn0.a aVar = new rn0.a();
        aVar.f347176p = b5Var.D0() != null ? b5Var.D0().f258304q : 0;
        aVar.f347178r = b5Var.D0() != null ? b5Var.D0().f258305r : 0;
        aVar.f347179s = b5Var.D0() != null ? b5Var.D0().f258306s : 0;
        if (r07Var != null) {
            boolean z16 = r07Var.f408620g;
            aVar.f347165e = z16;
            if (z16 && (sr5Var = r07Var.f408619f) != null) {
                aVar.f347166f = sr5Var.f410128d;
                aVar.f347167g = sr5Var.f410129e;
                aVar.f347168h = sr5Var.f410130f;
                aVar.f347169i = sr5Var.f410131g;
                aVar.f347170j = sr5Var.f410132h;
                aVar.f347171k = sr5Var.f410135n;
                aVar.f347173m = sr5Var.f410134m;
                aVar.f347172l = sr5Var.f410133i;
            }
            boolean z17 = r07Var.f408623m;
            aVar.f347183w = z17;
            if (z17) {
                qVar.f347462o2 = 1;
            }
        }
        aVar.K = h6Var != null ? h6Var.f12124a : false;
        qVar.f(aVar);
    }

    public final void c(String str, di5.p pVar) {
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        if (!com.tencent.mm.pluginsdk.model.app.w.d(str)) {
            pVar.invoke(3, null);
            return;
        }
        pVar.invoke(1, null);
        ((rd5.t0) rd5.t0.f344539d).h(new p6(str, pVar), "SendWXMediaMessageCopyFile");
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x0614  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.Context r29, android.content.Intent r30, com.tencent.mm.pluginsdk.model.app.m r31, com.tencent.mm.opensdk.modelmsg.WXMediaMessage r32, java.util.LinkedList r33, int r34, boolean r35, boolean r36, java.lang.String r37, int r38, java.lang.String r39, int r40, b45.g6 r41, b45.h6 r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1639
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b45.a7.d(android.content.Context, android.content.Intent, com.tencent.mm.pluginsdk.model.app.m, com.tencent.mm.opensdk.modelmsg.WXMediaMessage, java.util.LinkedList, int, boolean, boolean, java.lang.String, int, java.lang.String, int, b45.g6, b45.h6):void");
    }

    public final void f(rn0.q qVar, WXMediaMessage wXMediaMessage) {
        WXMediaMessage.IMediaObject iMediaObject;
        if (qVar == null || wXMediaMessage == null || (iMediaObject = wXMediaMessage.mediaObject) == null) {
            return;
        }
        if (!(iMediaObject instanceof WXDynamicVideoMiniProgramObject)) {
            if (iMediaObject instanceof WXMiniProgramObject) {
                kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject");
                qVar.f347462o2 = ((WXMiniProgramObject) iMediaObject).disableforward;
                return;
            }
            return;
        }
        kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXDynamicVideoMiniProgramObject");
        WXDynamicVideoMiniProgramObject wXDynamicVideoMiniProgramObject = (WXDynamicVideoMiniProgramObject) iMediaObject;
        rn0.a aVar = new rn0.a();
        byte[] thumbData = wXMediaMessage.thumbData;
        if (thumbData != null) {
            kotlin.jvm.internal.o.f(thumbData, "thumbData");
            if (!(thumbData.length == 0)) {
                byte[] bArr = wXMediaMessage.thumbData;
                int length = bArr.length;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(length));
                arrayList.add(0);
                arrayList.add(bArr);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/transmit/SendWXMediaMessageHelper", "fillWeishiVideoData", "(Lcom/tencent/mm/message/AppMessage$Content;Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/ui/transmit/SendWXMediaMessageHelper", "fillWeishiVideoData", "(Lcom/tencent/mm/message/AppMessage$Content;Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                if (bitmapDecodeByteArray != null) {
                    aVar.f347186z = bitmapDecodeByteArray.getWidth();
                    aVar.A = bitmapDecodeByteArray.getHeight();
                }
            }
        }
        aVar.B = wXDynamicVideoMiniProgramObject.videoSource;
        aVar.C = wXDynamicVideoMiniProgramObject.appThumbUrl;
        aVar.D = 1;
        qVar.f(aVar);
        qVar.f347462o2 = wXDynamicVideoMiniProgramObject.disableforward;
        qVar.f347491w = null;
    }

    public final String g(com.tencent.mm.pluginsdk.model.app.m mVar) {
        String str = mVar.field_appId;
        String strA = nt0.k2.a("app_" + mVar.field_appId);
        nt0.k2.d().c(strA, true).i("prePublishId", "app_" + mVar.field_appId);
        kotlin.jvm.internal.o.d(strA);
        return strA;
    }

    public final com.tencent.mm.pluginsdk.model.app.a h(boolean z16, String str, String str2, h6 h6Var) {
        com.tencent.mm.pluginsdk.model.app.a aVar = new com.tencent.mm.pluginsdk.model.app.a();
        aVar.f178584a = z16 ? 1 : 0;
        aVar.f178585b = str;
        aVar.f178586c = str2;
        aVar.f178587d = h6Var != null ? h6Var.f12125b : null;
        aVar.f178588e = h6Var != null ? h6Var.f12126c : null;
        aVar.f178589f = h6Var != null ? h6Var.f12127d : null;
        aVar.f178590g = h6Var != null ? h6Var.f12128e : 0;
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(com.tencent.mm.pluginsdk.model.app.m r21, com.tencent.mm.opensdk.modelmsg.WXMediaMessage r22, java.util.LinkedList r23, java.lang.String r24, java.lang.String r25, int r26, boolean r27, boolean r28, java.lang.String r29, java.lang.String r30, java.lang.Object r31, b45.g6 r32, b45.h6 r33) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b45.a7.j(com.tencent.mm.pluginsdk.model.app.m, com.tencent.mm.opensdk.modelmsg.WXMediaMessage, java.util.LinkedList, java.lang.String, java.lang.String, int, boolean, boolean, java.lang.String, java.lang.String, java.lang.Object, b45.g6, b45.h6):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(com.tencent.mm.pluginsdk.model.app.m r17, com.tencent.mm.opensdk.modelmsg.WXMediaMessage r18, java.util.LinkedList r19, boolean r20, boolean r21, b45.g6 r22, b45.h6 r23, com.tencent.mm.modelmulti.WxaInfo r24) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b45.a7.k(com.tencent.mm.pluginsdk.model.app.m, com.tencent.mm.opensdk.modelmsg.WXMediaMessage, java.util.LinkedList, boolean, boolean, b45.g6, b45.h6, com.tencent.mm.modelmulti.WxaInfo):void");
    }
}
