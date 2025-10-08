package wi5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes14.dex */
public class i1 extends g {

    /* renamed from: f */
    public final ti5.m f392349f;

    /* renamed from: g */
    public final ek5.g f392350g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i1(ti5.m mVar, ek5.g gVar, ui5.k kVar) {
        this(mVar, gVar, kVar, sj5.i.f356884d);
        if (mVar == null) {
            v(0);
            throw null;
        }
        if (gVar == null) {
            v(1);
            throw null;
        }
        if (kVar != null) {
        } else {
            v(2);
            throw null;
        }
    }

    public static /* synthetic */ void v(int i16) {
        String str = (i16 == 7 || i16 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i16 == 7 || i16 == 8) ? 2 : 3];
        switch (i16) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i16 == 7) {
            objArr[1] = "getValue";
        } else if (i16 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i16) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i16 != 7 && i16 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ti5.m
    public ti5.m e() {
        ti5.m mVar = this.f392349f;
        if (mVar != null) {
            return mVar;
        }
        v(8);
        throw null;
    }

    @Override // ti5.r1
    public ek5.g getValue() {
        ek5.g gVar = this.f392350g;
        if (gVar != null) {
            return gVar;
        }
        v(7);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(ti5.m mVar, ek5.g gVar, ui5.k kVar, sj5.g gVar2) {
        super(kVar, gVar2);
        if (mVar == null) {
            v(3);
            throw null;
        }
        if (gVar == null) {
            v(4);
            throw null;
        }
        if (kVar == null) {
            v(5);
            throw null;
        }
        if (gVar2 != null) {
            this.f392349f = mVar;
            this.f392350g = gVar;
            return;
        }
        v(6);
        throw null;
    }
}
