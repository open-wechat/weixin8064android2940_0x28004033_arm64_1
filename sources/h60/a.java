package h60;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a */
    public static final String f259217a;

    /* renamed from: b */
    public static final String f259218b;

    /* renamed from: c */
    public static final String f259219c;

    static {
        String str = q7.b("newlife") + '/';
        m2.j("MicroMsg.NewLife.NewLifePathRouter", "NEW_LIFE_ROOT=" + str, null);
        String str2 = str + "cache/image/";
        m2.j("MicroMsg.NewLife.NewLifePathRouter", "NEW_LIFE_MEDIA_IMAGE_DIR=" + str2, null);
        f259217a = str2;
        String str3 = q7.b("newlife/posting") + '/';
        m2.j("MicroMsg.NewLife.NewLifePathRouter", "NEWLIFE_POSTING_ROOT=" + str3, null);
        f259218b = str3;
        String str4 = str3 + "media_tmp/";
        m2.j("MicroMsg.NewLife.NewLifePathRouter", "POST_MEDIA_TMP_DIR=" + str4, null);
        f259219c = str4;
    }
}
