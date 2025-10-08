package ul4;

import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;

/* loaded from: classes13.dex */
public class e {

    /* renamed from: a */
    public int f374081a;

    /* renamed from: b */
    public int f374082b;

    /* renamed from: c */
    public int f374083c;

    /* renamed from: d */
    public int f374084d;

    /* renamed from: e */
    public final sl4.a f374085e;

    public e(sl4.a aVar) {
        this.f374085e = aVar;
        this.f374081a = -1;
        this.f374082b = -1;
        this.f374083c = -1;
        this.f374084d = -1;
    }

    public int a() {
        int i16;
        int i17;
        int i18;
        int i19 = this.f374081a;
        if (i19 >= 0 && (i16 = this.f374082b) >= 0 && (i17 = this.f374083c) >= 0 && (i18 = this.f374084d) >= 0 && i19 <= i17 && (i19 != i17 || i16 <= i18)) {
            sl4.a aVar = this.f374085e;
            pl4.c cVarL = ((NoteEditorUI) aVar).C1.l(i19);
            pl4.c cVarL2 = ((NoteEditorUI) aVar).C1.l(this.f374083c);
            if (cVarL != null && cVarL2 != null) {
                int i26 = this.f374081a;
                int i27 = this.f374083c;
                if (i26 == i27 && this.f374082b == this.f374084d) {
                    return 1;
                }
                return (i26 == i27 && cVarL.c() == 1) ? 2 : 3;
            }
        }
        return 0;
    }

    public String toString() {
        return "NoteSelectInfo{sp=" + this.f374081a + ", so=" + this.f374082b + ", ep=" + this.f374083c + ", eo=" + this.f374084d + '}';
    }

    public e(sl4.a aVar, int i16, int i17, int i18, int i19) {
        this.f374085e = aVar;
        this.f374081a = i16;
        this.f374082b = i17;
        this.f374083c = i18;
        this.f374084d = i19;
    }
}
