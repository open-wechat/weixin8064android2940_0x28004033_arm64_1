package fq1;

import android.os.Handler;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Handler.Callback {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f232814d;

    /* renamed from: e, reason: collision with root package name */
    public final int f232815e;

    public a(c cVar, Handler handler, int i16) {
        this.f232814d = handler;
        this.f232815e = i16;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        Handler handler = this.f232814d;
        if (this.f232815e != i16) {
            handler.handleMessage(message);
            return true;
        }
        try {
            handler.handleMessage(message);
            return true;
        } catch (IndexOutOfBoundsException unused) {
            m2.e("MicroMsg.GetTextBeforeCursorFix", "catch IndexOutOfBoundsException", null);
            return true;
        }
    }
}
