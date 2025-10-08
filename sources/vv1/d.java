package vv1;

import gl.e6;
import ht4.e0;

/* loaded from: classes7.dex */
public class d extends e6 {
    public static final e0 B = e6.initAutoDBInfo(d.class);

    @Override // gl.e6, ht4.f0
    public e0 getDBInfo() {
        return B;
    }

    public String toString() {
        return (("{username: " + this.field_username + " ranknum: " + this.field_ranknum + " score: " + this.field_score) + " likeCount:" + this.field_likecount + " selfLikeState:" + this.field_selfLikeState) + "}";
    }
}
