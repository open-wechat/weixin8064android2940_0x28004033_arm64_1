package kr2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import di5.p;
import dz0.w6;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import pp2.f5;
import vh5.l;

/* loaded from: classes9.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ byte[] f293752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f293753e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(byte[] bArr, c cVar, Continuation continuation) {
        super(2, continuation);
        this.f293752d = bArr;
        this.f293753e = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f293752d, this.f293753e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        String strSubstring;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            com.tencent.mm.flutter.plugin.proto.b bVar = new com.tencent.mm.flutter.plugin.proto.b();
            bVar.parseFrom(this.f293752d);
            Object obj2 = ((w6) ((f5) n0.c(f5.class))).eh(bVar.f63946e, bVar.f63947f, 2).f319908e;
            FinderObject finderObject = obj2 instanceof FinderObject ? (FinderObject) obj2 : null;
            if (finderObject != null) {
                c cVar = this.f293753e;
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                if (objectDesc != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                    r64.a aVarHb = ((w6) ((f5) n0.c(f5.class))).hb(finderMedia, finderObject.getId(), true);
                    if (aVarHb != null) {
                        q64.c cVar2 = q64.c.f333499a;
                        String str = aVarHb.f342883s;
                        if (str == null) {
                            str = "";
                        }
                        String str2 = aVarHb.f342885u;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = aVarHb.f342884t;
                        if (str3 == null) {
                            str3 = "";
                        }
                        int i16 = aVarHb.f342865a;
                        String str4 = aVarHb.f342866b;
                        if (str4 == null) {
                            str4 = "xV2";
                        }
                        String str5 = aVarHb.f342867c;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = aVarHb.f342868d;
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = aVarHb.f342882r;
                        if (str7 == null) {
                            str7 = "";
                        }
                        cVar.getClass();
                        q64.b bVarB = cVar2.b(str, str2, str3, i16, str4, str5, str6, str7, null, "MicroMsg.FinderCdnTaskFactory");
                        bVarB.U1 = bVar.f63946e;
                        bVarB.Y1 = aVarHb.f342886v;
                        bVarB.Z1 = aVarHb.f342887w;
                        bVarB.f333491a2 = aVarHb.f342871g * 1000;
                        bVarB.f333492b2 = aVarHb.f342888x;
                        String nickname = finderObject.getNickname();
                        if (nickname == null) {
                            nickname = "";
                        }
                        bVarB.f333493c2 = nickname;
                        FinderObjectDesc objectDesc2 = finderObject.getObjectDesc();
                        String description = objectDesc2 != null ? objectDesc2.getDescription() : null;
                        if (description == null) {
                            description = "";
                        }
                        bVarB.f333494d2 = description;
                        if (TextUtils.isEmpty(description)) {
                            strSubstring = "";
                        } else {
                            strSubstring = description.substring(0, Math.min(4, description.length()));
                            o.f(strSubstring, "substring(...)");
                        }
                        bVarB.f333495e2 = strSubstring;
                        return bVarB;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
