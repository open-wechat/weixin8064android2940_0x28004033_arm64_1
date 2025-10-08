package j42;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.f1;
import wq4.w26;
import y42.t2;

/* loaded from: classes2.dex */
public abstract class b0 {
    public static final f1 a(FinderJumpInfo finderJumpInfo) {
        LinkedList<w26> style;
        Object next;
        if (finderJumpInfo == null || (style = finderJumpInfo.getStyle()) == null) {
            return null;
        }
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w26 w26Var = (w26) next;
            boolean z16 = true;
            if (w26Var.getInteger(1) != 8 || w26Var.getInteger(2) != 10) {
                z16 = false;
            }
            if (z16) {
                break;
            }
        }
        w26 w26Var2 = (w26) next;
        if (w26Var2 != null) {
            return (f1) w26Var2.getCustom(13);
        }
        return null;
    }

    public static final f1 b(FinderObject finderObject) {
        FinderJumpInfo finderJumpInfoS;
        if (finderObject == null || (finderJumpInfoS = i0.s(finderObject)) == null) {
            return null;
        }
        return a(finderJumpInfoS);
    }

    public static final oh5.l c(FinderJumpInfo finderJumpInfo) {
        NativeInfo native_info;
        String necessary_params;
        if (finderJumpInfo != null && (native_info = finderJumpInfo.getNative_info()) != null && (necessary_params = native_info.getNecessary_params()) != null) {
            m2.j("FinderExt", "[getOpParams] necessaryParams:".concat(necessary_params), null);
            try {
                JSONObject jSONObject = new JSONObject(necessary_params);
                return new oh5.l(Integer.valueOf(jSONObject.optInt("op_switch", 0)), Integer.valueOf(jSONObject.optInt("hide_flag", 0)));
            } catch (JSONException unused) {
            }
        }
        return new oh5.l(0, 0);
    }

    public static final String d(FinderJumpInfo finderJumpInfo) {
        kotlin.jvm.internal.o.g(finderJumpInfo, "<this>");
        StringBuilder sb6 = new StringBuilder("jump_id=");
        sb6.append(finderJumpInfo.getJump_id());
        sb6.append("#jump_type=");
        sb6.append(finderJumpInfo.getJumpinfo_type());
        sb6.append("#business_type=");
        sb6.append(finderJumpInfo.getBusiness_type());
        sb6.append("#wording=");
        sb6.append(finderJumpInfo.getWording());
        sb6.append("#style=");
        LinkedList<w26> style = finderJumpInfo.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(style, 10));
        for (w26 w26Var : style) {
            arrayList.add("pos=" + w26Var.getInteger(1) + "#style=" + w26Var.getInteger(2) + "#screen=" + w26Var.getInteger(0) + "#delayAppearTime=" + w26Var.getInteger(11) + "#appearTime=" + w26Var.getInteger(14) + "#disappearTime=" + w26Var.getInteger(15) + "#condition=" + w26Var.getInteger(20));
        }
        sb6.append(arrayList);
        return sb6.toString();
    }

    public static final boolean e(FinderJumpInfo finderJumpInfo, Context context, Integer num) {
        kotlin.jvm.internal.o.g(context, "context");
        if (finderJumpInfo == null) {
            return false;
        }
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429628r = 8;
        l0Var.f429629s = 10;
        l0Var.f429619i = "timeline";
        l0Var.I = num;
        t2.f429717a.f(context, l0Var, 1, null);
        return true;
    }

    public static final boolean f(FinderObject finderObject, c75.s0 holder, Integer num) {
        FinderJumpInfo finderJumpInfoS;
        kotlin.jvm.internal.o.g(finderObject, "<this>");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!i0.B(finderObject) || (finderJumpInfoS = i0.s(finderObject)) == null) {
            return false;
        }
        y42.l0 l0Var = new y42.l0(finderJumpInfoS);
        l0Var.f429628r = 8;
        l0Var.f429629s = 10;
        l0Var.f429619i = "timeline";
        l0Var.I = num;
        t2 t2Var = t2.f429717a;
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        t2Var.f(context, l0Var, 1, holder);
        return true;
    }

    public static final FinderJumpInfo g(String str) {
        if (x8.K0(str)) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 2);
        try {
            FinderJumpInfo finderJumpInfoCreate = FinderJumpInfo.create();
            finderJumpInfoCreate.parseFrom(bArrDecode);
            return finderJumpInfoCreate;
        } catch (IOException e16) {
            m2.e("FinderExt", "parse accountJumpInfo failed: %s", e16);
            return null;
        }
    }
}
