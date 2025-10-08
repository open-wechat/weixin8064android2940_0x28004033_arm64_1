package pk3;

import android.text.TextUtils;
import android.widget.Button;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import gj4.j;
import gj4.y2;
import i80.m;
import i80.v;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class e extends jj4.a {

    /* renamed from: d */
    public static final e f327993d = new e();

    @Override // gj4.q2
    public boolean a(j env, y2 msg) throws NumberFormatException {
        o.g(env, "env");
        o.g(msg, "msg");
        int iHashCode = env.f247396a.hashCode();
        String str = (String) msg.f247333a.get("content");
        if (str == null) {
            str = "";
        }
        String str2 = (String) msg.f247333a.get("selectedStartIndex");
        if (str2 == null) {
            str2 = "0";
        }
        String str3 = (String) msg.f247333a.get("selectedEndIndex");
        String str4 = str3 != null ? str3 : "0";
        int i16 = Integer.parseInt(str2);
        int i17 = Integer.parseInt(str4);
        m2.j("MicroMsg.JsApiSelectedTextChanged", "JsApi-Call: key:" + iHashCode + " select content:" + str + ", selectedStartIndex:" + str2 + ", selectedEndIndex:" + str4, null);
        v vVar = (v) ((ConcurrentHashMap) ok3.a.f320348a).get(Integer.valueOf(iHashCode));
        if (vVar != null) {
            vVar.f268235e = str;
            vVar.f268236f = i16;
            vVar.f268237g = i17;
            Button button = vVar.f268240j;
            if (button != null) {
                button.setEnabled(!TextUtils.isEmpty(str));
            }
            m mVar = vVar.f268242l;
            if (mVar != null) {
                vm2.m mVar2 = ((vm2.d) mVar).f384645a;
                FinderJumpInfo finderJumpInfo = mVar2.f384641f;
                if (finderJumpInfo != null) {
                    finderJumpInfo.setWording(str);
                }
                vm2.m.l(mVar2);
                FinderJumpInfo finderJumpInfo2 = mVar2.f384641f;
                if (finderJumpInfo2 != null) {
                    finderJumpInfo2.setWording(mVar2.f384656h);
                }
            }
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return CodecError.CONFIG_SURFACE_NOT_VALID;
    }

    @Override // gj4.q2
    public String c() {
        return "selectedTextChanged";
    }
}
