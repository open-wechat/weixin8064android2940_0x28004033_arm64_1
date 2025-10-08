package qi5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jk5.c0;
import kk5.c2;
import kk5.d3;
import kk5.l2;
import kk5.n2;
import kk5.o0;
import kk5.z2;
import ph5.p0;
import ph5.r0;
import ti5.d1;
import ti5.e1;
import ti5.l0;
import ti5.o1;
import ti5.p1;
import ti5.q1;
import ti5.v0;
import wi5.u0;
import wi5.x0;
import wi5.z0;

/* loaded from: classes14.dex */
public abstract class o {

    /* renamed from: e */
    public static final sj5.g f337498e = sj5.g.m("<built-ins module>");

    /* renamed from: a */
    public x0 f337499a;

    /* renamed from: b */
    public final jk5.x f337500b;

    /* renamed from: c */
    public final jk5.v f337501c;

    /* renamed from: d */
    public final c0 f337502d;

    public o(c0 c0Var) {
        if (c0Var == null) {
            a(0);
            throw null;
        }
        this.f337502d = c0Var;
        jk5.u uVar = (jk5.u) c0Var;
        uVar.b(new k(this));
        this.f337500b = uVar.b(new l(this));
        this.f337501c = uVar.c(new m(this));
    }

    public static boolean A(ti5.m mVar) {
        if (mVar != null) {
            return wj5.i.j(mVar, d.class, false) != null;
        }
        a(9);
        throw null;
    }

    public static boolean B(o0 o0Var, sj5.e eVar) {
        if (o0Var == null) {
            a(98);
            throw null;
        }
        if (eVar != null) {
            return K(o0Var.w0(), eVar);
        }
        a(99);
        throw null;
    }

    public static boolean C(o0 o0Var, sj5.e eVar) {
        if (o0Var == null) {
            a(135);
            throw null;
        }
        if (eVar != null) {
            return B(o0Var, eVar) && !o0Var.x0();
        }
        a(136);
        throw null;
    }

    public static boolean D(ti5.m mVar) {
        if (mVar == null) {
            a(162);
            throw null;
        }
        if (mVar.a().getAnnotations().A(w.f337543n)) {
            return true;
        }
        if (!(mVar instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) mVar;
        boolean zX = o1Var.x();
        p1 p1VarC = o1Var.c();
        q1 q1VarB = o1Var.b();
        if (p1VarC != null && D(p1VarC)) {
            if (!zX) {
                return true;
            }
            if (q1VarB != null && D(q1VarB)) {
                return true;
            }
        }
        return false;
    }

    public static boolean E(o0 o0Var, sj5.e eVar) {
        if (o0Var == null) {
            a(106);
            throw null;
        }
        if (eVar != null) {
            return !o0Var.x0() && B(o0Var, eVar);
        }
        a(107);
        throw null;
    }

    public static boolean F(o0 o0Var) {
        if (o0Var == null) {
            a(137);
            throw null;
        }
        if (o0Var != null) {
            return B(o0Var, w.f337530c) && !z2.f(o0Var);
        }
        a(139);
        throw null;
    }

    public static boolean G(o0 o0Var) {
        if (o0Var != null) {
            ti5.j jVarI = o0Var.w0().i();
            return (jVarI == null || s(jVarI) == null) ? false : true;
        }
        a(92);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean H(kk5.o0 r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L33
            boolean r1 = r4.x0()
            r2 = 0
            if (r1 != 0) goto L32
            kk5.c2 r4 = r4.w0()
            ti5.j r4 = r4.i()
            boolean r1 = r4 instanceof ti5.g
            r3 = 1
            if (r1 == 0) goto L2e
            ti5.g r4 = (ti5.g) r4
            if (r4 == 0) goto L28
            qi5.r r4 = u(r4)
            if (r4 == 0) goto L23
            r4 = r3
            goto L24
        L23:
            r4 = r2
        L24:
            if (r4 == 0) goto L2e
            r4 = r3
            goto L2f
        L28:
            r4 = 97
            a(r4)
            throw r0
        L2e:
            r4 = r2
        L2f:
            if (r4 == 0) goto L32
            r2 = r3
        L32:
            return r2
        L33:
            r4 = 95
            a(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: qi5.o.H(kk5.o0):boolean");
    }

    public static boolean I(ti5.g gVar) {
        if (gVar != null) {
            return c(gVar, w.f337528b) || c(gVar, w.f337530c);
        }
        a(108);
        throw null;
    }

    public static boolean J(o0 o0Var) {
        return o0Var != null && E(o0Var, w.f337536g);
    }

    public static boolean K(c2 c2Var, sj5.e eVar) {
        if (c2Var == null) {
            a(102);
            throw null;
        }
        if (eVar != null) {
            ti5.j jVarI = c2Var.i();
            return (jVarI instanceof ti5.g) && c(jVarI, eVar);
        }
        a(103);
        throw null;
    }

    public static boolean L(ti5.m mVar) {
        if (mVar == null) {
            a(10);
            throw null;
        }
        while (mVar != null) {
            if (mVar instanceof d1) {
                return ((z0) ((d1) mVar)).f392461h.h(x.f337565j);
            }
            mVar = mVar.e();
        }
        return false;
    }

    public static /* synthetic */ void a(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case k2.CTRL_INDEX /* 85 */:
            case 87:
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
            case 74:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case m51.u.CTRL_INDEX /* 78 */:
            case 79:
            case 80:
            case 81:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case k2.CTRL_INDEX /* 85 */:
            case 87:
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                i17 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
            case 74:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case m51.u.CTRL_INDEX /* 78 */:
            case 79:
            case 80:
            case 81:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case k2.CTRL_INDEX /* 85 */:
            case 87:
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case m51.u.CTRL_INDEX /* 78 */:
            case 90:
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
            case 104:
            case 108:
            case 109:
            case 144:
            case 147:
            case 148:
            case 150:
            case 158:
            case e0.CTRL_INDEX /* 159 */:
            case 160:
            case 161:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 136:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
            case 92:
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
            case 94:
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
            case 98:
            case 100:
            case 106:
            case 110:
            case 111:
            case 112:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
            case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
            case 145:
            case 146:
            case u1.CTRL_INDEX /* 149 */:
            case 151:
            case 152:
            case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case 72:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                objArr[0] = "kotlinType";
                break;
            case 79:
            case 83:
                objArr[0] = "projectionType";
                break;
            case 80:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case 102:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i16) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
            case 74:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case m51.u.CTRL_INDEX /* 78 */:
            case 79:
            case 80:
            case 81:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case 23:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case 26:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case 28:
                objArr[1] = "getKMutableProperty0";
                break;
            case 29:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case 31:
                objArr[1] = "getIterator";
                break;
            case 32:
                objArr[1] = "getIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterable";
                break;
            case 34:
                objArr[1] = "getMutableIterator";
                break;
            case 35:
                objArr[1] = "getCollection";
                break;
            case 36:
                objArr[1] = "getMutableCollection";
                break;
            case 37:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case 41:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case 45:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case 51:
                objArr[1] = "getAnyType";
                break;
            case 52:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case 55:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case 56:
                objArr[1] = "getNumberType";
                break;
            case s1.CTRL_INDEX /* 57 */:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case a9.CTRL_INDEX /* 59 */:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                objArr[1] = "getFloatType";
                break;
            case 62:
                objArr[1] = "getDoubleType";
                break;
            case 63:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case 65:
                objArr[1] = "getUnitType";
                break;
            case 66:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case 70:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case k2.CTRL_INDEX /* 85 */:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i16) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case k2.CTRL_INDEX /* 85 */:
            case 87:
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 72:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case m51.u.CTRL_INDEX /* 78 */:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 79:
            case 80:
            case 81:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                objArr[2] = "getArrayType";
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                objArr[2] = "getEnumType";
                break;
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                objArr[2] = "isArray";
                break;
            case 90:
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                objArr[2] = "isPrimitiveType";
                break;
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case 101:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 102:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case 105:
                objArr[2] = "classFqNameEquals";
                break;
            case 106:
            case 107:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 108:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 109:
            case 110:
                objArr[2] = "isAny";
                break;
            case 111:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case 112:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 114:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case 120:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case 122:
                objArr[2] = "isFloat";
                break;
            case 123:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case 125:
                objArr[2] = "isUByte";
                break;
            case 126:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case 132:
                objArr[2] = "isULongArray";
                break;
            case 133:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 135:
            case 136:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 140:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                objArr[2] = "isDefaultBound";
                break;
            case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                objArr[2] = "isUnit";
                break;
            case 144:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case 148:
            case u1.CTRL_INDEX /* 149 */:
                objArr[2] = "isEnum";
                break;
            case 150:
            case 151:
                objArr[2] = "isComparable";
                break;
            case 152:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
                objArr[2] = "isListOrNullableList";
                break;
            case 154:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 158:
                objArr[2] = "isThrowable";
                break;
            case e0.CTRL_INDEX /* 159 */:
                objArr[2] = "isKClass";
                break;
            case 160:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 75:
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case k2.CTRL_INDEX /* 85 */:
            case 87:
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case 54:
            case 68:
            case 72:
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
            case 74:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case m51.u.CTRL_INDEX /* 78 */:
            case 79:
            case 80:
            case 81:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static kk5.z0 b(o oVar, String str) {
        if (str == null) {
            oVar.getClass();
            a(47);
            throw null;
        }
        kk5.z0 z0VarK = oVar.k(str).k();
        if (z0VarK != null) {
            return z0VarK;
        }
        a(48);
        throw null;
    }

    public static boolean c(ti5.j jVar, sj5.e eVar) {
        if (jVar == null) {
            a(104);
            throw null;
        }
        if (eVar != null) {
            return jVar.getName().equals(eVar.g()) && eVar.equals(wj5.i.g(jVar));
        }
        a(105);
        throw null;
    }

    public static r s(ti5.m mVar) {
        if (mVar == null) {
            a(78);
            throw null;
        }
        if (!((HashSet) w.f337529b0).contains(mVar.getName())) {
            return null;
        }
        return (r) ((HashMap) w.f337533d0).get(wj5.i.g(mVar));
    }

    public static r u(ti5.m mVar) {
        if (mVar == null) {
            a(77);
            throw null;
        }
        if (!((HashSet) w.f337527a0).contains(mVar.getName())) {
            return null;
        }
        return (r) ((HashMap) w.f337531c0).get(wj5.i.g(mVar));
    }

    public static boolean y(o0 o0Var) {
        if (o0Var != null) {
            return B(o0Var, w.f337528b);
        }
        a(140);
        throw null;
    }

    public static boolean z(o0 o0Var) {
        if (o0Var != null) {
            return B(o0Var, w.f337537h);
        }
        a(89);
        throw null;
    }

    public void d(boolean z16) {
        sj5.g moduleName = f337498e;
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        c0 storageManager = this.f337502d;
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        x0 x0Var = new x0(moduleName, storageManager, this, null, null, null, 48, null);
        this.f337499a = x0Var;
        c.f337488a.getClass();
        e1 providerForModuleContent = ((hk5.c) ((c) b.f337483b.getValue())).a(this.f337502d, this.f337499a, m(), q(), e(), z16);
        kotlin.jvm.internal.o.g(providerForModuleContent, "providerForModuleContent");
        x0Var.f392448n = providerForModuleContent;
        x0 x0Var2 = this.f337499a;
        x0Var2.getClass();
        List listU0 = ph5.z.u0(new x0[]{x0Var2});
        r0 r0Var = r0.f327433d;
        x0Var2.f392447m = new u0(listU0, r0Var, p0.f327427d, r0Var);
    }

    public vi5.b e() {
        return vi5.a.f382934a;
    }

    public kk5.z0 f() {
        kk5.z0 z0VarK = k("Any").k();
        if (z0VarK != null) {
            return z0VarK;
        }
        a(51);
        throw null;
    }

    public o0 g(o0 o0Var) {
        sj5.b bVarF;
        sj5.b bVar;
        ti5.g gVarA;
        kk5.z0 z0VarK = null;
        if (o0Var == null) {
            a(68);
            throw null;
        }
        if (z(o0Var)) {
            if (o0Var.u0().size() != 1) {
                throw new IllegalStateException();
            }
            o0 type = ((l2) o0Var.u0().get(0)).getType();
            if (type != null) {
                return type;
            }
            a(69);
            throw null;
        }
        o0 o0VarH = z2.h(o0Var);
        o0 o0Var2 = (o0) ((n) ((jk5.o) this.f337500b).invoke()).f337497b.get(o0VarH);
        if (o0Var2 != null) {
            return o0Var2;
        }
        if (o0VarH == null) {
            wj5.i.a(20);
            throw null;
        }
        int i16 = wj5.i.f392520a;
        ti5.j jVarI = o0VarH.w0().i();
        v0 v0VarE = jVarI == null ? null : wj5.i.e(jVarI);
        if (v0VarE != null) {
            ti5.j jVarI2 = o0VarH.w0().i();
            if (jVarI2 != null) {
                Set set = b0.f337484a;
                sj5.g name = jVarI2.getName();
                kotlin.jvm.internal.o.g(name, "name");
                if (b0.f337487d.contains(name) && (bVarF = ak5.f.f(jVarI2)) != null && (bVar = (sj5.b) b0.f337485b.get(bVarF)) != null && (gVarA = l0.a(v0VarE, bVar)) != null) {
                    z0VarK = gVarA.k();
                }
            }
            if (z0VarK != null) {
                return z0VarK;
            }
        }
        throw new IllegalStateException("not array: " + o0Var);
    }

    public kk5.z0 h(d3 d3Var, o0 o0Var) {
        if (d3Var == null) {
            a(83);
            throw null;
        }
        if (o0Var != null) {
            int i16 = ui5.k.Z0;
            return i(d3Var, o0Var, ui5.i.f373303a);
        }
        a(84);
        throw null;
    }

    public kk5.z0 i(d3 d3Var, o0 o0Var, ui5.k kVar) {
        if (d3Var == null) {
            a(79);
            throw null;
        }
        if (o0Var == null) {
            a(80);
            throw null;
        }
        if (kVar != null) {
            return kk5.r0.c(kk5.s1.b(kVar), k("Array"), Collections.singletonList(new n2(d3Var, o0Var)));
        }
        a(81);
        throw null;
    }

    public ti5.g j(sj5.c cVar) {
        if (cVar == null) {
            a(12);
            throw null;
        }
        ti5.g gVarB = ti5.s.b(l(), cVar, bj5.d.f16551d);
        if (gVarB != null) {
            return gVarB;
        }
        a(13);
        throw null;
    }

    public final ti5.g k(String str) {
        if (str == null) {
            a(14);
            throw null;
        }
        ti5.g gVar = (ti5.g) ((jk5.r) this.f337501c).invoke(sj5.g.k(str));
        if (gVar != null) {
            return gVar;
        }
        a(15);
        throw null;
    }

    public x0 l() {
        x0 x0Var = this.f337499a;
        x0Var.getClass();
        if (x0Var != null) {
            return x0Var;
        }
        a(7);
        throw null;
    }

    public Iterable m() {
        List listSingletonList = Collections.singletonList(new ri5.a(this.f337502d, l()));
        if (listSingletonList != null) {
            return listSingletonList;
        }
        a(5);
        throw null;
    }

    public kk5.z0 n() {
        kk5.z0 z0VarP = p();
        if (z0VarP != null) {
            return z0VarP;
        }
        a(53);
        throw null;
    }

    public kk5.z0 o() {
        kk5.z0 z0VarK = k("Nothing").k();
        if (z0VarK != null) {
            return z0VarK;
        }
        a(49);
        throw null;
    }

    public kk5.z0 p() {
        kk5.z0 z0VarA0 = f().A0(true);
        if (z0VarA0 != null) {
            return z0VarA0;
        }
        a(52);
        throw null;
    }

    public vi5.f q() {
        return vi5.e.f382936a;
    }

    public kk5.z0 r(r rVar) {
        if (rVar == null) {
            a(74);
            throw null;
        }
        kk5.z0 z0Var = (kk5.z0) ((n) ((jk5.o) this.f337500b).invoke()).f337496a.get(rVar);
        if (z0Var != null) {
            return z0Var;
        }
        a(75);
        throw null;
    }

    public kk5.z0 t(r rVar) {
        if (rVar == null) {
            a(54);
            throw null;
        }
        if (rVar == null) {
            a(16);
            throw null;
        }
        kk5.z0 z0VarK = k(rVar.f337515d.h()).k();
        if (z0VarK != null) {
            return z0VarK;
        }
        a(55);
        throw null;
    }

    public kk5.z0 v() {
        kk5.z0 z0VarK = k("String").k();
        if (z0VarK != null) {
            return z0VarK;
        }
        a(66);
        throw null;
    }

    public ti5.g w(int i16) {
        ti5.g gVarJ = j(x.f337561f.c(sj5.g.k(ri5.l.f346430c.f346432b + i16)));
        if (gVarJ != null) {
            return gVarJ;
        }
        a(18);
        throw null;
    }

    public kk5.z0 x() {
        kk5.z0 z0VarK = k("Unit").k();
        if (z0VarK != null) {
            return z0VarK;
        }
        a(65);
        throw null;
    }
}
