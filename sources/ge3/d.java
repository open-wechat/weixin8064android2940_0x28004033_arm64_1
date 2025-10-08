package ge3;

import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.audio.a0;
import com.tencent.mm.plugin.appbrand.jsapi.audio.c0;
import com.tencent.mm.plugin.patmsg.ui.AvatarPatTipImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class d extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public long f237779a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f237780b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, Looper looper) {
        super(looper);
        this.f237780b = jVar;
        this.f237779a = 0L;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        m2.j("MicroMsg.PatHandler", "click msg %d", Integer.valueOf(message.what));
        int i16 = message.what;
        j jVar = this.f237780b;
        switch (i16) {
            case a0.CTRL_INDEX /* 290 */:
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = this.f237779a;
                if (j16 <= 0 || jCurrentTimeMillis - j16 >= j.f237790f) {
                    sendMessageDelayed(jVar.f237795e.obtainMessage(291, message.obj), j.f237790f);
                } else {
                    m2.j("MicroMsg.PatHandler", "double click", null);
                    removeMessages(291);
                    sendMessage(jVar.f237795e.obtainMessage(292, message.obj));
                }
                this.f237779a = jCurrentTimeMillis;
                break;
            case 291:
                de3.l lVar = jVar.f237791a;
                if (lVar != null && lVar.getOnClickListener() != null) {
                    m2.j("MicroMsg.PatHandler", "single click", null);
                    jVar.f237791a.getOnClickListener().onClick((View) message.obj);
                }
                this.f237779a = 0L;
                break;
            case 292:
                de3.l lVar2 = jVar.f237791a;
                if (!((lVar2 == null || lVar2.getDoubleClickListener() == null) ? false : jVar.f237791a.getDoubleClickListener().a((View) message.obj)) && jVar.f237791a != null) {
                    jVar.d();
                }
                this.f237779a = 0L;
                break;
            case c0.CTRL_INDEX /* 293 */:
                ((AvatarPatTipImageView) jVar.f237792b).f144093i.dismiss();
                break;
        }
    }
}
