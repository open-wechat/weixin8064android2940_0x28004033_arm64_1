package gu4;

import android.content.Intent;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.service.MMIntentService;

/* loaded from: classes11.dex */
public final class m extends q3 {

    /* renamed from: a */
    public final /* synthetic */ MMIntentService f256204a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(MMIntentService mMIntentService, ee5.b bVar) {
        super(bVar);
        this.f256204a = mMIntentService;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Intent intent = (Intent) message.obj;
        MMIntentService mMIntentService = this.f256204a;
        mMIntentService.j(intent);
        int i16 = message.arg1;
        m2.j(mMIntentService.b(), "%s stopSelf() startId = %d mStartId = %d", "MicroMsg.MMService", Integer.valueOf(i16), Integer.valueOf(mMIntentService.f182720d));
        if (i16 == mMIntentService.f182720d) {
            mMIntentService.a(new Intent(), "stop");
        }
    }
}
