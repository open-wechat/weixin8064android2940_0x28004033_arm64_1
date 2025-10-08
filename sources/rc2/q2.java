package rc2;

import android.content.Context;
import android.graphics.Color;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import md2.k4;
import wq4.ag2;
import wq4.ew0;
import wq4.lx1;
import wq4.nu0;

/* loaded from: classes.dex */
public final class q2 implements n2 {

    /* renamed from: a, reason: collision with root package name */
    public final ag2 f344282a;

    public q2(ag2 promoteInfo) {
        kotlin.jvm.internal.o.g(promoteInfo, "promoteInfo");
        this.f344282a = promoteInfo;
    }

    @Override // rc2.n2
    public String a() {
        return null;
    }

    @Override // rc2.n2
    public String b() {
        return ah0.v.t(k4.f304092a.f0(this.f344282a));
    }

    @Override // rc2.n2
    public String c() {
        ag2 ag2Var = this.f344282a;
        int integer = ag2Var.getInteger(2);
        if (integer == 1) {
            Context context = a3.f181960a;
            Object[] objArr = new Object[2];
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            objArr[0] = Integer.valueOf(nu0Var != null ? nu0Var.getInteger(4) : 0);
            nu0 nu0Var2 = (nu0) ag2Var.getCustom(0);
            objArr[1] = Integer.valueOf(nu0Var2 != null ? nu0Var2.getInteger(5) : 0);
            return context.getString(R.string.fbb, objArr);
        }
        if (integer != 2) {
            return "";
        }
        Context context2 = a3.f181960a;
        Object[] objArr2 = new Object[2];
        ew0 ew0Var = (ew0) ag2Var.getCustom(1);
        objArr2[0] = Integer.valueOf(ew0Var != null ? ew0Var.getInteger(4) : 0);
        ew0 ew0Var2 = (ew0) ag2Var.getCustom(1);
        objArr2[1] = Integer.valueOf(ew0Var2 != null ? ew0Var2.getInteger(5) : 0);
        return context2.getString(R.string.gjp, objArr2);
    }

    @Override // rc2.n2
    public String d() {
        return "";
    }

    @Override // rc2.n2
    public lx1 e() {
        lx1 lx1Var = new lx1();
        lx1Var.set(0, 20);
        lx1Var.set(2, new com.tencent.mm.protobuf.g(this.f344282a.toByteArray()));
        return lx1Var;
    }

    @Override // rc2.n2
    public oh5.l f() {
        return new oh5.l(Integer.valueOf(R.raw.finder_icon_video_playlist_fill), Integer.valueOf(Color.parseColor("#CFB177")));
    }

    @Override // rc2.n2
    public Object getData() {
        return this.f344282a;
    }

    @Override // rc2.n2
    public String getTitle() {
        String string;
        String string2;
        ag2 ag2Var = this.f344282a;
        int integer = ag2Var.getInteger(2);
        String str = "";
        if (integer == 1) {
            Context context = a3.f181960a;
            Object[] objArr = new Object[1];
            nu0 nu0Var = (nu0) ag2Var.getCustom(0);
            if (nu0Var != null && (string = nu0Var.getString(1)) != null) {
                str = string;
            }
            objArr[0] = str;
            return context.getString(R.string.f47632fy4, objArr);
        }
        if (integer != 2) {
            return "";
        }
        Context context2 = a3.f181960a;
        Object[] objArr2 = new Object[1];
        ew0 ew0Var = (ew0) ag2Var.getCustom(1);
        if (ew0Var != null && (string2 = ew0Var.getString(1)) != null) {
            str = string2;
        }
        objArr2[0] = str;
        return context2.getString(R.string.gvd, objArr2);
    }

    @Override // rc2.n2
    public int getType() {
        return 20;
    }
}
