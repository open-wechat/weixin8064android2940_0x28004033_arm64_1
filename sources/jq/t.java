package jq;

import com.tencent.mm.storage.y2;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a */
    public final int f282001a;

    /* renamed from: b */
    public final String f282002b;

    public t(int i16, String str) {
        this.f282001a = i16;
        this.f282002b = str;
    }

    public final void a() {
        y2 y2Var;
        y2 y2Var2;
        int i16 = this.f282001a;
        if (i16 == 1) {
            y2Var = y2.USERINFO_EMOJI_SYNC_CAPTURE_EMOJI_BATCH_DOWNLOAD_BOOLEAN;
            y2Var2 = y2.USERINFO_EMOJI_NEXT_CAPTURE_BATCH_DOWNLOAD_TIME_LONG;
        } else {
            y2Var = y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN;
            y2Var2 = y2.USERINFO_EMOJI_NEXT_CUSTOM_BATCH_DOWNLOAD_TIME_LONG;
        }
        new t0(i16, this.f282002b, new s(y2Var2, y2Var, this));
    }
}
