package com.tencent.mm.plugin.magicbrush.api;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b"}, d2 = {"com/tencent/mm/plugin/magicbrush/api/IMBNetworkService$Key", "", "Lcom/tencent/mm/plugin/magicbrush/api/IMBNetworkService$Key;", "<init>", "(Ljava/lang/String;I)V", "Download", "CDNDownload", "Request", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IMBNetworkService$Key {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ IMBNetworkService$Key[] $VALUES;
    public static final IMBNetworkService$Key Download = new IMBNetworkService$Key("Download", 0);
    public static final IMBNetworkService$Key CDNDownload = new IMBNetworkService$Key("CDNDownload", 1);
    public static final IMBNetworkService$Key Request = new IMBNetworkService$Key("Request", 2);

    private static final /* synthetic */ IMBNetworkService$Key[] $values() {
        return new IMBNetworkService$Key[]{Download, CDNDownload, Request};
    }

    static {
        IMBNetworkService$Key[] iMBNetworkService$KeyArr$values = $values();
        $VALUES = iMBNetworkService$KeyArr$values;
        $ENTRIES = b.a(iMBNetworkService$KeyArr$values);
    }

    private IMBNetworkService$Key(String str, int i16) {
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static IMBNetworkService$Key valueOf(String str) {
        return (IMBNetworkService$Key) Enum.valueOf(IMBNetworkService$Key.class, str);
    }

    public static IMBNetworkService$Key[] values() {
        return (IMBNetworkService$Key[]) $VALUES.clone();
    }
}
