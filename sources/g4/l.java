package g4;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* loaded from: classes14.dex */
public final class l implements k {

    /* renamed from: a */
    public final ClipData f235907a;

    /* renamed from: b */
    public final int f235908b;

    /* renamed from: c */
    public final int f235909c;

    /* renamed from: d */
    public final Uri f235910d;

    /* renamed from: e */
    public final Bundle f235911e;

    public l(i iVar) {
        ClipData clipData = iVar.f235886a;
        clipData.getClass();
        this.f235907a = clipData;
        int i16 = iVar.f235887b;
        f4.h.c(i16, 0, 5, oa.b.SOURCE);
        this.f235908b = i16;
        int i17 = iVar.f235888c;
        if ((i17 & 1) == i17) {
            this.f235909c = i17;
            this.f235910d = iVar.f235889d;
            this.f235911e = iVar.f235890e;
        } else {
            throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i17) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
        }
    }

    @Override // g4.k
    public ContentInfo a() {
        return null;
    }

    @Override // g4.k
    public ClipData b() {
        return this.f235907a;
    }

    @Override // g4.k
    public Uri c() {
        return this.f235910d;
    }

    @Override // g4.k
    public Bundle getExtras() {
        return this.f235911e;
    }

    @Override // g4.k
    public int getFlags() {
        return this.f235909c;
    }

    @Override // g4.k
    public int getSource() {
        return this.f235908b;
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("ContentInfoCompat{clip=");
        sb6.append(this.f235907a.getDescription());
        sb6.append(", source=");
        int i16 = this.f235908b;
        sb6.append(i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? String.valueOf(i16) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sb6.append(", flags=");
        int i17 = this.f235909c;
        sb6.append((i17 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i17));
        Uri uri = this.f235910d;
        if (uri == null) {
            str = "";
        } else {
            str = ", hasLinkUri(" + uri.toString().length() + ")";
        }
        sb6.append(str);
        sb6.append(this.f235911e != null ? ", hasExtras" : "");
        sb6.append("}");
        return sb6.toString();
    }
}
