package x2;

import java.text.CharacterIterator;

/* loaded from: classes12.dex */
public class a implements CharacterIterator {

    /* renamed from: d, reason: collision with root package name */
    public final int f419464d;

    /* renamed from: e, reason: collision with root package name */
    public final int f419465e;

    /* renamed from: f, reason: collision with root package name */
    public int f419466f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f419467g;

    public a(CharSequence charSequence, int i16, int i17) {
        this.f419467g = charSequence;
        this.f419466f = i16;
        this.f419464d = i16;
        this.f419465e = i17;
    }

    @Override // java.text.CharacterIterator
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public char current() {
        int i16 = this.f419466f;
        if (i16 == this.f419465e) {
            return '\uffff';
        }
        return this.f419467g.charAt(i16);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f419466f = this.f419464d;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f419464d;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f419465e;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f419466f;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i16 = this.f419464d;
        int i17 = this.f419465e;
        if (i16 == i17) {
            this.f419466f = i17;
            return '\uffff';
        }
        int i18 = i17 - 1;
        this.f419466f = i18;
        return this.f419467g.charAt(i18);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i16 = this.f419466f + 1;
        this.f419466f = i16;
        int i17 = this.f419465e;
        if (i16 < i17) {
            return this.f419467g.charAt(i16);
        }
        this.f419466f = i17;
        return '\uffff';
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i16 = this.f419466f;
        if (i16 <= this.f419464d) {
            return '\uffff';
        }
        int i17 = i16 - 1;
        this.f419466f = i17;
        return this.f419467g.charAt(i17);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i16) {
        if (this.f419464d > i16 || i16 > this.f419465e) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f419466f = i16;
        return current();
    }
}
