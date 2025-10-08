package g4;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class l1 implements OnReceiveContentListener {

    /* renamed from: a, reason: collision with root package name */
    public final o0 f235912a;

    public l1(o0 o0Var) {
        this.f235912a = o0Var;
    }

    @Override // android.view.OnReceiveContentListener
    public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        Pair pairCreate;
        j jVar = new j(contentInfo);
        m mVar = new m(jVar);
        o15.d dVar = (o15.d) this.f235912a;
        dVar.getClass();
        ClipData clipDataB = jVar.b();
        int i16 = 1;
        int i17 = 0;
        if (clipDataB.getItemCount() == 1) {
            boolean z16 = clipDataB.getItemAt(0).getUri() != null;
            pairCreate = Pair.create(z16 ? mVar : null, z16 ? null : mVar);
        } else {
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            for (int i18 = 0; i18 < clipDataB.getItemCount(); i18++) {
                ClipData.Item itemAt = clipDataB.getItemAt(i18);
                if (itemAt.getUri() != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(itemAt);
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(itemAt);
                }
            }
            Pair pairCreate2 = arrayList == null ? Pair.create(null, clipDataB) : arrayList2 == null ? Pair.create(clipDataB, null) : Pair.create(m.a(clipDataB.getDescription(), arrayList), m.a(clipDataB.getDescription(), arrayList2));
            if (pairCreate2.first == null) {
                pairCreate = Pair.create(null, mVar);
            } else if (pairCreate2.second == null) {
                pairCreate = Pair.create(mVar, null);
            } else {
                int i19 = Build.VERSION.SDK_INT;
                h gVar = i19 >= 31 ? new g(mVar) : new i(mVar);
                gVar.a((ClipData) pairCreate2.first);
                m mVarBuild = gVar.build();
                h gVar2 = i19 >= 31 ? new g(mVar) : new i(mVar);
                gVar2.a((ClipData) pairCreate2.second);
                pairCreate = Pair.create(mVarBuild, gVar2.build());
            }
        }
        m mVar2 = (m) pairCreate.first;
        m mVar3 = (m) pairCreate.second;
        if (mVar2 != null) {
            ClipData clipDataB2 = mVar2.f235914a.b();
            int i26 = 0;
            while (i17 < clipDataB2.getItemCount()) {
                Uri uri = clipDataB2.getItemAt(i17).getUri();
                if (x8.W0(uri)) {
                    String type = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().getType(uri);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaContentReceiver", "type:%s", type);
                    if (x8.K0(type) || !type.startsWith("image/")) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaContentReceiver", "not image , uri:%s", type, uri);
                    } else {
                        try {
                            o15.c cVar = dVar.f315956a;
                            if (cVar != null) {
                                com.tencent.mm.pluginsdk.ui.chat.c1 c1Var = (com.tencent.mm.pluginsdk.ui.chat.c1) cVar;
                                if (uri == null) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "uri is null!!", null);
                                } else {
                                    ChatFooter chatFooter = c1Var.f179916b;
                                    try {
                                        if (chatFooter.f179754s1) {
                                            i16 = 1;
                                            chatFooter.f179760t1 = true;
                                            ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.pluginsdk.ui.chat.b1(c1Var, uri));
                                        } else {
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "not support paste img!!", null);
                                            i16 = 1;
                                        }
                                    } catch (IOException unused) {
                                        i16 = 1;
                                    }
                                }
                                i26 = i16;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaContentReceiver", "getUriListener is null", null);
                            }
                        } catch (IOException unused2) {
                        }
                    }
                }
                i17++;
            }
            i17 = i26;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaContentReceiver", "uriContent is null", null);
        }
        if (i17 == 0 && mVar3 == null && mVar2 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaContentReceiver", "no process, remaining is null , return uriContent !!", null);
        } else {
            mVar2 = mVar3;
        }
        if (mVar2 == null) {
            return null;
        }
        if (mVar2 == mVar) {
            return contentInfo;
        }
        ContentInfo contentInfoA = mVar2.f235914a.a();
        Objects.requireNonNull(contentInfoA);
        return contentInfoA;
    }
}
