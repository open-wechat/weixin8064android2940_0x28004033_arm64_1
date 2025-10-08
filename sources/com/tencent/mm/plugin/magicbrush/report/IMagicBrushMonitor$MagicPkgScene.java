package com.tencent.mm.plugin.magicbrush.report;

import kotlin.Metadata;
import wh5.a;
import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0015"}, d2 = {"com/tencent/mm/plugin/magicbrush/report/IMagicBrushMonitor$MagicPkgScene", "", "Lcom/tencent/mm/plugin/magicbrush/report/IMagicBrushMonitor$MagicPkgScene;", "", "value", "I", "getValue", "()I", "<init>", "(Ljava/lang/String;II)V", "AutoPreCheck", "AutoCheck", "Clean", "Check", "Download", "IPXXDownload", "DownloadFinish", "Update", "UpdateMulti", "Get", "GetMulti", "mb-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class IMagicBrushMonitor$MagicPkgScene {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ IMagicBrushMonitor$MagicPkgScene[] $VALUES;
    private final int value;
    public static final IMagicBrushMonitor$MagicPkgScene AutoPreCheck = new IMagicBrushMonitor$MagicPkgScene("AutoPreCheck", 0, 0);
    public static final IMagicBrushMonitor$MagicPkgScene AutoCheck = new IMagicBrushMonitor$MagicPkgScene("AutoCheck", 1, 1);
    public static final IMagicBrushMonitor$MagicPkgScene Clean = new IMagicBrushMonitor$MagicPkgScene("Clean", 2, 2);
    public static final IMagicBrushMonitor$MagicPkgScene Check = new IMagicBrushMonitor$MagicPkgScene("Check", 3, 3);
    public static final IMagicBrushMonitor$MagicPkgScene Download = new IMagicBrushMonitor$MagicPkgScene("Download", 4, 4);
    public static final IMagicBrushMonitor$MagicPkgScene IPXXDownload = new IMagicBrushMonitor$MagicPkgScene("IPXXDownload", 5, 5);
    public static final IMagicBrushMonitor$MagicPkgScene DownloadFinish = new IMagicBrushMonitor$MagicPkgScene("DownloadFinish", 6, 6);
    public static final IMagicBrushMonitor$MagicPkgScene Update = new IMagicBrushMonitor$MagicPkgScene("Update", 7, 7);
    public static final IMagicBrushMonitor$MagicPkgScene UpdateMulti = new IMagicBrushMonitor$MagicPkgScene("UpdateMulti", 8, 8);
    public static final IMagicBrushMonitor$MagicPkgScene Get = new IMagicBrushMonitor$MagicPkgScene("Get", 9, 9);
    public static final IMagicBrushMonitor$MagicPkgScene GetMulti = new IMagicBrushMonitor$MagicPkgScene("GetMulti", 10, 10);

    private static final /* synthetic */ IMagicBrushMonitor$MagicPkgScene[] $values() {
        return new IMagicBrushMonitor$MagicPkgScene[]{AutoPreCheck, AutoCheck, Clean, Check, Download, IPXXDownload, DownloadFinish, Update, UpdateMulti, Get, GetMulti};
    }

    static {
        IMagicBrushMonitor$MagicPkgScene[] iMagicBrushMonitor$MagicPkgSceneArr$values = $values();
        $VALUES = iMagicBrushMonitor$MagicPkgSceneArr$values;
        $ENTRIES = b.a(iMagicBrushMonitor$MagicPkgSceneArr$values);
    }

    private IMagicBrushMonitor$MagicPkgScene(String str, int i16, int i17) {
        this.value = i17;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static IMagicBrushMonitor$MagicPkgScene valueOf(String str) {
        return (IMagicBrushMonitor$MagicPkgScene) Enum.valueOf(IMagicBrushMonitor$MagicPkgScene.class, str);
    }

    public static IMagicBrushMonitor$MagicPkgScene[] values() {
        return (IMagicBrushMonitor$MagicPkgScene[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
