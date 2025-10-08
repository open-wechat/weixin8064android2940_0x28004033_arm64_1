package i55;

import java.text.CharacterIterator;

/* loaded from: classes12.dex */
public class a implements CharacterIterator {

    /* renamed from: d, reason: collision with root package name */
    public final int f267134d;

    /* renamed from: e, reason: collision with root package name */
    public final int f267135e;

    /* renamed from: f, reason: collision with root package name */
    public int f267136f;

    /* renamed from: g, reason: collision with root package name */
    public final CharSequence f267137g;

    public a(CharSequence charSequence, int i16, int i17) {
        this.f267137g = charSequence;
        this.f267136f = i16;
        this.f267134d = i16;
        this.f267135e = i17;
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
        int i16 = this.f267136f;
        if (i16 == this.f267135e) {
            return '\uffff';
        }
        return this.f267137g.charAt(i16);
    }

    @Override // java.text.CharacterIterator
    public char first() {
        this.f267136f = this.f267134d;
        return current();
    }

    @Override // java.text.CharacterIterator
    public int getBeginIndex() {
        return this.f267134d;
    }

    @Override // java.text.CharacterIterator
    public int getEndIndex() {
        return this.f267135e;
    }

    @Override // java.text.CharacterIterator
    public int getIndex() {
        return this.f267136f;
    }

    @Override // java.text.CharacterIterator
    public char last() {
        int i16 = this.f267134d;
        int i17 = this.f267135e;
        if (i16 == i17) {
            this.f267136f = i17;
            return '\uffff';
        }
        int i18 = i17 - 1;
        this.f267136f = i18;
        return this.f267137g.charAt(i18);
    }

    @Override // java.text.CharacterIterator
    public char next() {
        int i16 = this.f267136f + 1;
        this.f267136f = i16;
        int i17 = this.f267135e;
        if (i16 < i17) {
            return this.f267137g.charAt(i16);
        }
        this.f267136f = i17;
        return '\uffff';
    }

    @Override // java.text.CharacterIterator
    public char previous() {
        int i16 = this.f267136f;
        if (i16 <= this.f267134d) {
            return '\uffff';
        }
        int i17 = i16 - 1;
        this.f267136f = i17;
        return this.f267137g.charAt(i17);
    }

    @Override // java.text.CharacterIterator
    public char setIndex(int i16) {
        if (this.f267134d > i16 || i16 > this.f267135e) {
            return current();
        }
        this.f267136f = i16;
        return current();
    }
}
