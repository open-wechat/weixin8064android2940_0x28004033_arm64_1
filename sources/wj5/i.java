package wj5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kk5.c2;
import kk5.o0;
import ti5.k1;
import ti5.q1;
import ti5.t0;
import ti5.v0;
import ti5.z1;
import wi5.d1;
import wi5.z0;

/* loaded from: classes14.dex */
public abstract class i {

    /* renamed from: a */
    public static final /* synthetic */ int f392520a = 0;

    static {
        new sj5.c("kotlin.jvm.JvmName");
    }

    public static /* synthetic */ void a(int i16) {
        String str;
        int i17;
        switch (i16) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 47:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            case 94:
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i16) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 47:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            case 94:
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                i17 = 2;
                break;
            default:
                i17 = 3;
                break;
        }
        Object[] objArr = new Object[i17];
        switch (i16) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
            case 64:
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 47:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            case 94:
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 68:
            case 69:
            case 70:
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
            case m51.u.CTRL_INDEX /* 78 */:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = oa.b.LOCATION;
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case 81:
                objArr[0] = "annotated";
                break;
            case k2.CTRL_INDEX /* 85 */:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i16) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 65:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 72:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
                objArr[1] = "getContainingSourceFile";
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                objArr[1] = "getAllDescriptors";
                break;
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i16) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 47:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            case 94:
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case s1.CTRL_INDEX /* 57 */:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case a9.CTRL_INDEX /* 59 */:
                objArr[2] = "unwrapFakeOverride";
                break;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 70:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case m51.u.CTRL_INDEX /* 78 */:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                objArr[2] = "getContainingSourceFile";
                break;
            case k2.CTRL_INDEX /* 85 */:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                objArr[2] = "getPropertyByName";
                break;
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                objArr[2] = "getDirectMember";
                break;
            case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i16) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 47:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 60:
            case 62:
            case 63:
            case 65:
            case 72:
            case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
            case 94:
            case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static void b(ti5.b bVar, Set set) {
        if (bVar == null) {
            a(73);
            throw null;
        }
        if (set == null) {
            a(74);
            throw null;
        }
        if (set.contains(bVar)) {
            return;
        }
        Iterator it = bVar.a().i().iterator();
        while (it.hasNext()) {
            ti5.b bVarA = ((ti5.b) it.next()).a();
            b(bVarA, set);
            set.add(bVarA);
        }
    }

    public static ti5.g c(o0 o0Var) {
        if (o0Var == null) {
            a(45);
            throw null;
        }
        c2 c2VarW0 = o0Var.w0();
        if (c2VarW0 == null) {
            a(46);
            throw null;
        }
        ti5.g gVar = (ti5.g) c2VarW0.i();
        if (gVar != null) {
            return gVar;
        }
        a(47);
        throw null;
    }

    public static v0 d(ti5.m mVar) {
        if (mVar == null) {
            a(21);
            throw null;
        }
        v0 v0VarE = e(mVar);
        if (v0VarE != null) {
            return v0VarE;
        }
        a(22);
        throw null;
    }

    public static v0 e(ti5.m mVar) {
        if (mVar == null) {
            a(23);
            throw null;
        }
        while (mVar != null) {
            if (mVar instanceof v0) {
                return (v0) mVar;
            }
            if (mVar instanceof k1) {
                return ((wi5.o0) ((k1) mVar)).f392390f;
            }
            mVar = mVar.e();
        }
        return null;
    }

    public static z1 f(ti5.m mVar) {
        if (mVar == null) {
            a(82);
            throw null;
        }
        if (mVar instanceof q1) {
            mVar = ((d1) ((q1) mVar)).s0();
        }
        if (!(mVar instanceof ti5.p)) {
            return z1.f364937a;
        }
        z1 z1VarB = ((ti5.p) mVar).getSource().b();
        if (z1VarB != null) {
            return z1VarB;
        }
        a(83);
        throw null;
    }

    public static sj5.e g(ti5.m mVar) {
        if (mVar != null) {
            sj5.c cVarH = h(mVar);
            return cVarH != null ? cVarH.i() : g(mVar.e()).b(mVar.getName());
        }
        a(2);
        throw null;
    }

    public static sj5.c h(ti5.m mVar) {
        if (mVar == null) {
            a(5);
            throw null;
        }
        if ((mVar instanceof v0) || mk5.m.f(mVar)) {
            return sj5.c.f356867c;
        }
        if (mVar instanceof k1) {
            return ((wi5.o0) ((k1) mVar)).f392391g;
        }
        if (mVar instanceof ti5.d1) {
            return ((z0) ((ti5.d1) mVar)).f392461h;
        }
        return null;
    }

    public static ti5.m i(ti5.m mVar, Class cls) {
        if (cls != null) {
            return j(mVar, cls, true);
        }
        a(18);
        throw null;
    }

    public static ti5.m j(ti5.m mVar, Class cls, boolean z16) {
        if (cls == null) {
            a(19);
            throw null;
        }
        if (mVar == null) {
            return null;
        }
        if (z16) {
            mVar = mVar.e();
        }
        while (mVar != null) {
            if (cls.isInstance(mVar)) {
                return mVar;
            }
            mVar = mVar.e();
        }
        return null;
    }

    public static ti5.g k(ti5.g gVar) {
        if (gVar == null) {
            a(44);
            throw null;
        }
        Iterator it = gVar.g().a().iterator();
        while (it.hasNext()) {
            ti5.g gVarC = c((o0) it.next());
            if (gVarC.j() != ti5.h.f364885e) {
                return gVarC;
            }
        }
        return null;
    }

    public static boolean l(ti5.m mVar) {
        if (mVar != null) {
            return o(mVar, ti5.h.f364884d) && mVar.getName().equals(sj5.i.f356881a);
        }
        a(34);
        throw null;
    }

    public static boolean m(ti5.m mVar) {
        return o(mVar, ti5.h.f364889i) && ((ti5.g) mVar).f0();
    }

    public static boolean n(ti5.m mVar) {
        if (mVar != null) {
            return o(mVar, ti5.h.f364887g);
        }
        a(36);
        throw null;
    }

    public static boolean o(ti5.m mVar, ti5.h hVar) {
        if (hVar != null) {
            return (mVar instanceof ti5.g) && ((ti5.g) mVar).j() == hVar;
        }
        a(37);
        throw null;
    }

    public static boolean p(ti5.m mVar) {
        if (mVar == null) {
            a(1);
            throw null;
        }
        while (true) {
            boolean z16 = false;
            if (mVar == null) {
                return false;
            }
            if (l(mVar)) {
                break;
            }
            if ((mVar instanceof ti5.q) && ((ti5.q) mVar).getVisibility() == ti5.f0.f364870f) {
                z16 = true;
            }
            if (z16) {
                break;
            }
            mVar = mVar.e();
        }
        return true;
    }

    public static boolean q(o0 o0Var, ti5.m mVar) {
        if (o0Var == null) {
            a(30);
            throw null;
        }
        if (mVar == null) {
            a(31);
            throw null;
        }
        ti5.j jVarI = o0Var.w0().i();
        if (jVarI == null) {
            return false;
        }
        ti5.m mVarA = jVarI.a();
        return (mVarA instanceof ti5.j) && (mVar instanceof ti5.j) && ((ti5.j) mVar).g().equals(((ti5.j) mVarA).g());
    }

    public static boolean r(ti5.m mVar) {
        return (o(mVar, ti5.h.f364884d) || o(mVar, ti5.h.f364885e)) && ((ti5.g) mVar).f() == t0.f364910f;
    }

    public static boolean s(ti5.g gVar, ti5.g gVar2) {
        if (gVar == null) {
            a(28);
            throw null;
        }
        if (gVar2 != null) {
            return t(gVar.k(), gVar2.a());
        }
        a(29);
        throw null;
    }

    public static boolean t(o0 o0Var, ti5.m mVar) {
        if (o0Var == null) {
            a(32);
            throw null;
        }
        if (mVar == null) {
            a(33);
            throw null;
        }
        if (q(o0Var, mVar)) {
            return true;
        }
        Iterator it = o0Var.w0().a().iterator();
        while (it.hasNext()) {
            if (t((o0) it.next(), mVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean u(ti5.m mVar) {
        return mVar != null && (mVar.e() instanceof ti5.d1);
    }

    public static ti5.d v(ti5.d dVar) {
        if (dVar == null) {
            a(59);
            throw null;
        }
        while (dVar.j() == ti5.c.FAKE_OVERRIDE) {
            Collection collectionI = dVar.i();
            if (collectionI.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + dVar);
            }
            dVar = (ti5.d) collectionI.iterator().next();
        }
        return dVar;
    }

    public static ti5.q w(ti5.q qVar) {
        if (qVar == null) {
            a(64);
            throw null;
        }
        if (qVar instanceof ti5.d) {
            return v((ti5.d) qVar);
        }
        if (qVar != null) {
            return qVar;
        }
        a(65);
        throw null;
    }
}
