package dn5;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes11.dex */
public class e implements FilenameFilter {

    /* renamed from: a */
    public final /* synthetic */ String f215107a;

    public e(f fVar, String str) {
        this.f215107a = str;
    }

    @Override // java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return str.startsWith(this.f215107a);
    }
}
