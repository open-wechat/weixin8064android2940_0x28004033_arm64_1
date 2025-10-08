package e45;

import android.app.Activity;
import android.graphics.BitmapFactory;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.mm.ui.chatting.j3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class e extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new bx4.a();
    }

    @Override // i10.i
    public boolean S3(y25.c action) {
        kotlin.jvm.internal.o.g(action, "action");
        dc.r(getActivity(), getContext().getString(R.string.f48748if3), dc.d(action.f428831b));
        return true;
    }

    @Override // i10.i
    public void V3(String toUser) throws Throwable {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        String strK = ((bx4.a) O3()).k();
        if (strK == null) {
            return;
        }
        EmojiInfo emojiInfoN = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(strK);
        long jL = emojiInfoN == null ? w6.l(strK) : w6.l(emojiInfoN.X0());
        String strX0 = emojiInfoN == null ? strK : emojiInfoN.X0();
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z16 = true;
        options.inJustDecodeBounds = true;
        com.tencent.mm.sdk.platformtools.x.F(strX0, options);
        if (options.outHeight <= ho.c.c() && options.outWidth <= ho.c.c()) {
            z16 = false;
        }
        if (jL > ho.c.a() || z16) {
            m2.j("MicroMsg.ForwardEmojiUIC", "emoji is over size. ", null);
            tw4.e1.x(getContext(), getString(R.string.bvm), "", getString(R.string.f48130fz1), new d(this));
        } else {
            if (emojiInfoN != null && jL > ho.c.e()) {
                j3.e(emojiInfoN, toUser, null);
                return;
            }
            uo4.a aVarAa = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa();
            Activity context = getContext();
            bx4.a aVar = (bx4.a) O3();
            if (((cu1.h) aVarAa).X(context, toUser, strK, aVar.getLong(aVar.f25376d + 0))) {
                return;
            }
            m2.e("MicroMsg.ForwardEmojiUIC", "Retransmit emoji failed.", null);
        }
    }
}
