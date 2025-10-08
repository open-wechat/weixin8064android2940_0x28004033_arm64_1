package b45;

import android.content.Context;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.wework.api.WWAPIFactory;
import com.tencent.wework.api.model.WWMediaBufferMessage;
import java.util.List;

/* loaded from: classes7.dex */
public class a6 implements p53.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f11970a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11971b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p53.w0 f11972c;

    public a6(u5 u5Var, Context context, int i16, p53.w0 w0Var) {
        this.f11970a = context;
        this.f11971b = i16;
        this.f11972c = w0Var;
    }

    @Override // p53.w0
    public void a(int i16, int i17, List list, byte[] bArr) {
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = dc.f188468a;
            WWMediaBufferMessage wWMediaBufferMessage = new WWMediaBufferMessage();
            wWMediaBufferMessage.f204135f = bArr;
            WWAPIFactory.a(this.f11970a).a(wWMediaBufferMessage, dc.d(this.f11971b));
        }
        this.f11972c.a(i16, i17, list, bArr);
    }
}
