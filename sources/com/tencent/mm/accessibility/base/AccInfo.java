package com.tencent.mm.accessibility.base;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/mm/accessibility/base/AccInfo;", "", "viewIdResourceName", "", MimeTypes.BASE_TYPE_TEXT, "contentDescription", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentDescription", "()Ljava/lang/String;", "hintText", "getHintText", "setHintText", "(Ljava/lang/String;)V", "getText", "getViewIdResourceName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "plugin-autoaccessibility_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class AccInfo {
    public static final int $stable = 8;
    private final String contentDescription;
    private String hintText;
    private final String text;
    private final String viewIdResourceName;

    public AccInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AccInfo copy$default(AccInfo accInfo, String str, String str2, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = accInfo.viewIdResourceName;
        }
        if ((i16 & 2) != 0) {
            str2 = accInfo.text;
        }
        if ((i16 & 4) != 0) {
            str3 = accInfo.contentDescription;
        }
        return accInfo.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getViewIdResourceName() {
        return this.viewIdResourceName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final AccInfo copy(String viewIdResourceName, String text, String contentDescription) {
        return new AccInfo(viewIdResourceName, text, contentDescription);
    }

    public boolean equals(Object other) {
        return other != null && hashCode() == other.hashCode();
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getHintText() {
        return this.hintText;
    }

    public final String getText() {
        return this.text;
    }

    public final String getViewIdResourceName() {
        return this.viewIdResourceName;
    }

    public int hashCode() {
        return (this.viewIdResourceName + this.text + this.contentDescription + this.hintText).hashCode();
    }

    public final void setHintText(String str) {
        o.g(str, "<set-?>");
        this.hintText = str;
    }

    public String toString() {
        return "AccInfo(viewIdResourceName=" + this.viewIdResourceName + ", text=" + this.text + ", contentDescription=" + this.contentDescription + ')';
    }

    public AccInfo(String str, String str2, String str3) {
        this.viewIdResourceName = str;
        this.text = str2;
        this.contentDescription = str3;
        this.hintText = "";
    }

    public /* synthetic */ AccInfo(String str, String str2, String str3, int i16, i iVar) {
        this((i16 & 1) != 0 ? "" : str, (i16 & 2) != 0 ? "" : str2, (i16 & 4) != 0 ? "" : str3);
    }
}
